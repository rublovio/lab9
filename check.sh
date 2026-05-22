#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
cd "$ROOT"

ARTIFACT="target/lab9-oop-webui-1.0.0.jar"
OUT_FILE="$(mktemp)"
SERVER_LOG="$(mktemp)"
PORT="${PORT:-7089}"

cleanup() {
    if [[ -n "${SERVER_PID:-}" ]] && kill -0 "$SERVER_PID" 2>/dev/null; then
        kill "$SERVER_PID" 2>/dev/null || true
        wait "$SERVER_PID" 2>/dev/null || true
    fi
    rm -f "$OUT_FILE" "$SERVER_LOG"
}
trap cleanup EXIT

echo "==> Build project"
mvn -q clean package

echo "==> Check CLI calculation"
java -jar "$ARTIFACT" calculate OHMS_LAW voltage=220 resistance=10 | tee "$OUT_FILE"

echo "==> Check stdin calculation"
java -jar "$ARTIFACT" --stdin <<'INPUT' | tee -a "$OUT_FILE"
CALCULATE HOOKE_FORCE stiffness=120 extension=0.25
END
INPUT

echo "==> Start WebUI server"
java -jar "$ARTIFACT" --port "$PORT" >"$SERVER_LOG" 2>&1 &
SERVER_PID="$!"

for _ in $(seq 1 80); do
    if curl -fsS "http://127.0.0.1:$PORT/health" >/dev/null 2>&1; then
        break
    fi
    sleep 0.25
done

curl -fsS "http://127.0.0.1:$PORT/" | tee -a "$OUT_FILE" >/dev/null
curl -fsS "http://127.0.0.1:$PORT/form?variant=OHMS_LAW" | tee -a "$OUT_FILE" >/dev/null
curl -fsS -X POST -d "variant=OHMS_LAW" -d "voltage=220" -d "resistance=10" \
    "http://127.0.0.1:$PORT/calculate" | tee -a "$OUT_FILE" >/dev/null

echo "==> Check expected output"

require_line() {
    local expected="$1"
    if grep -Fx -- "$expected" "$OUT_FILE" >/dev/null; then
        printf 'OK: %s\n' "$expected"
    else
        printf 'FAIL: missing line: %s\n' "$expected" >&2
        cat "$OUT_FILE" >&2
        cat "$SERVER_LOG" >&2
        exit 1
    fi
}

require_text() {
    local expected="$1"
    if grep -F -- "$expected" "$OUT_FILE" >/dev/null; then
        printf 'OK: contains %s\n' "$expected"
    else
        printf 'FAIL: missing text: %s\n' "$expected" >&2
        cat "$OUT_FILE" >&2
        cat "$SERVER_LOG" >&2
        exit 1
    fi
}

require_line "formula=OHMS_LAW"
require_line "title=Закон Ома"
require_line "result.value=22.000000"
require_line "result.unit=A"
require_line "STDIN mode"
require_line "formula=HOOKE_FORCE"
require_line "result.value=30.000000"
require_line "done"

require_text "Javalin + htmx + Pico CSS"
require_text "hx-post=\"/calculate\""
require_text "name=\"voltage\""
require_text "name=\"resistance\""
require_text "22.000000 A"

echo "==> All checks passed"

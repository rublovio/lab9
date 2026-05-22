#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
cd "$ROOT"

LOG_DIR="$ROOT/logs"
mkdir -p "$LOG_DIR"

LOG_FILE="$LOG_DIR/lab9-webui-flow-$(date +%Y%m%d-%H%M%S).log"

{
    echo "==> Lab WebUI execution flow"
    echo "==> Date: $(date -Is)"
    echo "==> Working directory: $ROOT"
    echo
    echo "==> Java:"
    java --version
    echo
    echo "==> Maven:"
    mvn --version
    echo
    echo "==> Running check.sh"
    ./check.sh
    echo
    echo "==> Flow finished successfully"
} 2>&1 | tee "$LOG_FILE"

echo "==> Log written to: $LOG_FILE"

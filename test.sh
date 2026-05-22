#!/usr/bin/env bash
set -euo pipefail

mvn clean package
java -jar target/lab9-oop-webui-1.0.0.jar --port 7070

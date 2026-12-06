#!/usr/bin/env bash
set -euo pipefail

if ! command -v java >/dev/null 2>&1; then
  echo "Java is not installed. Install JDK 21 first."
  exit 1
fi
if ! command -v mvn >/dev/null 2>&1; then
  echo "Maven is not installed. On Garuda/Arch, run: sudo pacman -S maven"
  exit 1
fi

export APP_USERNAME="${APP_USERNAME:-student}"
if [[ -z "${APP_PASSWORD:-}" ]]; then
  read -r -s -p "Create a local 3.14 password (at least 12 characters): " APP_PASSWORD
  echo
  export APP_PASSWORD
fi
if [[ ${#APP_PASSWORD} -lt 12 ]]; then
  echo "Password must contain at least 12 characters."
  exit 1
fi
export DATA_DIR="${DATA_DIR:-./data}"
mkdir -p "$DATA_DIR"
mvn spring-boot:run

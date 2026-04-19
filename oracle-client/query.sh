#!/bin/bash
set -e

HOST="${ORACLE_HOST:-host.docker.internal}"
PORT="${ORACLE_PORT:-1521}"
SERVICE="${ORACLE_SERVICE:-FREEPDB1}"

if [ -z "$ORACLE_USERNAME" ] || [ -z "$ORACLE_PASSWORD" ]; then
    echo "Error: ORACLE_USERNAME and ORACLE_PASSWORD must be set"
    exit 1
fi

if [ -z "$1" ]; then
    echo "Usage: docker run --rm oracle-client \"SELECT * FROM table\""
    exit 1
fi

sqlplus -s "${ORACLE_USERNAME}/${ORACLE_PASSWORD}@${HOST}:${PORT}/${SERVICE}" <<EOF
SET PAGESIZE 50000
SET LINESIZE 200
SET FEEDBACK OFF
SET HEADING ON
$1
EXIT;
EOF

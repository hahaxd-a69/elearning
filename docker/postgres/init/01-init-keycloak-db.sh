
#!/bin/bash
# ---------------------------------------------------------------------------
# Runs ONCE, only when the postgres data volume is empty.
# If you change this file you must `docker compose down -v` for it to re-run.
#
# Purpose: give Keycloak its OWN database + role, completely separate from the
# application database. If they share a database, Hibernate's ddl-auto will
# eventually drop or mangle Keycloak's ~90 internal tables and you will spend
# an afternoon wondering why the realm vanished.
# ---------------------------------------------------------------------------
set -euo pipefail

psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$POSTGRES_DB" <<-EOSQL
    CREATE ROLE ${KEYCLOAK_DB_USER} WITH LOGIN PASSWORD '${KEYCLOAK_DB_PASSWORD}';
    CREATE DATABASE ${KEYCLOAK_DB} OWNER ${KEYCLOAK_DB_USER};
    GRANT ALL PRIVILEGES ON DATABASE ${KEYCLOAK_DB} TO ${KEYCLOAK_DB_USER};
EOSQL

# Keycloak needs CREATE on the public schema (Postgres 15+ revoked this by default)
psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "${KEYCLOAK_DB}" <<-EOSQL
    GRANT ALL ON SCHEMA public TO ${KEYCLOAK_DB_USER};
EOSQL

echo "[init] Created database '${KEYCLOAK_DB}' owned by role '${KEYCLOAK_DB_USER}'"

DROP TABLE IF EXISTS "verification_tokens" CASCADE;
DROP TABLE IF EXISTS "users" CASCADE;

-- Drop Liquibase internal tracking tables
DROP TABLE IF EXISTS "databasechangeloglock" CASCADE;
DROP TABLE IF EXISTS "databasechangelog" CASCADE;
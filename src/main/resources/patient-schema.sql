SELECT 'Entered patient-schema.sql' AS message;


-- Ensure the pg_trgm extension is created for levenstein distance
CREATE EXTENSION IF NOT EXISTS pg_trgm;
--
-- Select * from pg_extension where extname = 'pg_trgm';
--
-- Select * from pg_extension;
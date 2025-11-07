-- Script pour corriger le problème de conversion de type montant_total
-- Exécuter ce script dans la base de données PostgreSQL avant de relancer l'application

-- 1. Sauvegarder les données existantes si nécessaire
-- CREATE TABLE locations_backup AS SELECT * FROM locations;

-- 2. Corriger la conversion de type avec USING
ALTER TABLE locations ALTER COLUMN montant_total TYPE bigint USING montant_total::bigint;

-- 3. Vérifier que la conversion s'est bien passée
SELECT column_name, data_type, is_nullable 
FROM information_schema.columns 
WHERE table_name = 'locations' AND column_name = 'montant_total';



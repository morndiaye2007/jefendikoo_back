-- Create table 'objet' if it does not exist (PostgreSQL)
CREATE TABLE IF NOT EXISTS objet (
  id BIGSERIAL PRIMARY KEY,
  nom VARCHAR(255) NOT NULL,
  description TEXT NOT NULL,
  prix_unitaire DOUBLE PRECISION NOT NULL,
  image VARCHAR(1000),
  statut_location INTEGER,
  categorie VARCHAR(255) NOT NULL,
  proprietaire_id BIGINT NOT NULL,
  CONSTRAINT fk_objet_proprietaire FOREIGN KEY (proprietaire_id)
    REFERENCES utilisateurs(id)
);

-- Helpful indexes (match entity @Index)
CREATE INDEX IF NOT EXISTS idx_objet_nom ON objet (nom);
CREATE INDEX IF NOT EXISTS idx_objet_categorie ON objet (categorie);
CREATE INDEX IF NOT EXISTS idx_objet_proprietaire ON objet (proprietaire_id);
CREATE INDEX IF NOT EXISTS idx_objet_statut ON objet (statut_location);


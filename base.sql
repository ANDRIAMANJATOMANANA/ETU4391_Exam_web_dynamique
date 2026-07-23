CREATE DATABASE ordinateur;

USE ordinateur;

CREATE TABLE marque (
    id_marque SERIAL PRIMARY KEY,
    libelle VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE modele (
    id_modele SERIAL PRIMARY KEY,
    libelle VARCHAR(100) NOT NULL,
    id_marque INT NOT NULL REFERENCES marque(id_marque)
);

CREATE TABLE ordinateur (
    id_ordinateur SERIAL PRIMARY KEY,
    id_modele INT NOT NULL REFERENCES modele(id_modele),
    ram INT NOT NULL,
    processeur VARCHAR(50),
    stockage INT NOT NULL
);
DROP TABLE IF EXISTS utilisateur CASCADE;
CREATE TABLE utilisateur (
    id_utilisateur SERIAL PRIMARY KEY,
    nom_utilisateur VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    mot_de_passe VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'user'
);

CREATE TABLE etat (
    id_etat SERIAL PRIMARY KEY,
    libelle VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE ordinateur_etat (
    id SERIAL PRIMARY KEY,
    id_ordinateur INT NOT NULL REFERENCES ordinateur(id_ordinateur),
    id_etat INT NOT NULL REFERENCES etat(id_etat),
    date_changement TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    observations VARCHAR(255)
);

INSERT INTO utilisateur (nom_utilisateur, email, mot_de_passe, role) VALUES
('admin', 'admin@gmail.com', 'admin123', 'admin'),
('user1', 'user1@gmail.com', 'password1', 'user'),
('user2', 'user2@gmail.com', 'password2', 'user');

INSERT INTO etat (libelle) VALUES
('Fonctionnel'),
('Hors service');

INSERT INTO marque (libelle) VALUES
('Dell'),
('HP'),
('Lenovo'),
('Acer');

INSERT INTO modele (libelle, id_marque) VALUES
('dell', 1),
('HP', 1),
('Lenovo', 1),
('HP', 1),
('DELL', 1),
('DELL', 1),
('Lenovo', 1),
('Acer', 1);


CREATE TABLE panne (
    id_panne SERIAL PRIMARY KEY,
    id_ordinateur INT NOT NULL REFERENCES ordinateur(id_ordinateur),
    type_panne VARCHAR(100) NOT NULL,
    nombre INT NOT NULL,
    date_panne DATE NOT NULL,
    observation VARCHAR(255)
);

INSERT INTO panne 
(id_ordinateur, type_panne, nombre, date_panne, observation)
VALUES
(1, 'Alimentation', 2, '2026-07-06', 'Problème alimentation'),
(2, 'Disque dur', 5, '2026-07-06', 'Disque endommagé'),
(3, 'Carte mère', 3, '2026-07-06', 'Carte mère défectueuse');

INSERT INTO ordinateur_etat
(id_ordinateur, id_etat, observations)
VALUES
(1, 1, 'Fonctionnel'),
(2, 2, 'Non fonctionnel'),
(3, 2, 'Non fonctionnel');
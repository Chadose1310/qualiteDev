-- PostgreSQL database dump (modifié avec client.id_facture)

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';
SET default_table_access_method = heap;

-- =============================
-- TABLE CAISSIER
-- =============================
CREATE SEQUENCE public.caissier_id_caissier_seq AS integer START WITH 1 INCREMENT BY 1 CACHE 1;

CREATE TABLE public.caissier (
    id_caissier integer NOT NULL DEFAULT nextval('public.caissier_id_caissier_seq'::regclass),
    nom character varying(50) NOT NULL,
    prenom character varying(50) NOT NULL,
    PRIMARY KEY (id_caissier)
);

-- =============================
-- TABLE POINTURE
-- =============================
CREATE SEQUENCE public.pointure_id_pointure_seq AS integer START WITH 1 INCREMENT BY 1 CACHE 1;

CREATE TABLE public.pointure (
    id_pointure integer NOT NULL DEFAULT nextval('public.pointure_id_pointure_seq'::regclass),
    taille integer NOT NULL,
    quantite integer NOT NULL,
    PRIMARY KEY (id_pointure)
);

-- =============================
-- TABLE PRODUIT
-- =============================
CREATE TABLE public.produit (
    reference character varying(10) NOT NULL,
    libelle character varying(100) NOT NULL,
    prix numeric(10,2) NOT NULL,
    id_pointure integer,
    PRIMARY KEY (reference),
    CONSTRAINT fk_pointure FOREIGN KEY (id_pointure)
        REFERENCES public.pointure (id_pointure)
        ON DELETE SET NULL
);

-- =============================
-- TABLE PANIER
-- =============================
CREATE SEQUENCE public.panier_id_panier_seq AS integer START WITH 1 INCREMENT BY 1 CACHE 1;

CREATE TABLE public.panier (
    id_panier integer NOT NULL DEFAULT nextval('public.panier_id_panier_seq'::regclass),
    PRIMARY KEY (id_panier)
);

CREATE TABLE public.panier_produit (
    id_panier integer NOT NULL,
    reference_produit character varying(50) NOT NULL,
    quantite integer DEFAULT 1 NOT NULL,
    PRIMARY KEY (id_panier, reference_produit),
    CONSTRAINT fk_panier FOREIGN KEY (id_panier)
        REFERENCES public.panier (id_panier)
        ON DELETE CASCADE,
    CONSTRAINT fk_produit_panier FOREIGN KEY (reference_produit)
        REFERENCES public.produit (reference)
        ON DELETE CASCADE
);

-- =============================
-- TABLE CLIENT
-- =============================
CREATE SEQUENCE public.client_id_client_seq AS integer START WITH 1 INCREMENT BY 1 CACHE 1;

CREATE TABLE public.client (
    id_client integer NOT NULL DEFAULT nextval('public.client_id_client_seq'::regclass),
    nom character varying(100) NOT NULL,
    siret character varying(14),
    id_panier integer,
    id_facture integer,
    PRIMARY KEY (id_client),
    CONSTRAINT fk_panier_client FOREIGN KEY (id_panier)
        REFERENCES public.panier (id_panier)
        ON DELETE SET NULL
);

-- =============================
-- TABLE FACTURE
-- =============================
CREATE SEQUENCE public.facture_id_facture_seq AS integer START WITH 1 INCREMENT BY 1 CACHE 1;

CREATE TABLE public.facture (
    id_facture integer NOT NULL DEFAULT nextval('public.facture_id_facture_seq'::regclass),
    date_facture date NOT NULL,
    somme_ttc numeric(10,2),
    prix_total numeric(10,2),
    id_caissier integer NOT NULL,
    id_client integer,
    PRIMARY KEY (id_facture),
    CONSTRAINT fk_caissier FOREIGN KEY (id_caissier)
        REFERENCES public.caissier (id_caissier)
        ON DELETE CASCADE,
    CONSTRAINT fk_client FOREIGN KEY (id_client)
        REFERENCES public.client (id_client)
        ON DELETE SET NULL
);

-- Ajout de la contrainte pour lier client.id_facture à facture
ALTER TABLE public.client
    ADD CONSTRAINT fk_facture_client FOREIGN KEY (id_facture)
    REFERENCES public.facture (id_facture)
    ON DELETE SET NULL;

-- =============================
-- TABLE FACTURE_PRODUIT
-- =============================
CREATE TABLE public.facture_produit (
    id_facture integer NOT NULL,
    reference_produit character varying(50) NOT NULL,
    quantite integer DEFAULT 1 NOT NULL,
    PRIMARY KEY (id_facture, reference_produit),
    CONSTRAINT fk_facture FOREIGN KEY (id_facture)
        REFERENCES public.facture (id_facture)
        ON DELETE CASCADE,
    CONSTRAINT fk_produit FOREIGN KEY (reference_produit)
        REFERENCES public.produit (reference)
        ON DELETE CASCADE
);

-- =============================
-- TABLE CAISSE
-- =============================
CREATE SEQUENCE public.caisse_id_caisse_seq AS integer START WITH 1 INCREMENT BY 1 CACHE 1;

CREATE TABLE public.caisse (
    id_caisse integer NOT NULL DEFAULT nextval('public.caisse_id_caisse_seq'::regclass),
    id_client integer,
    date_caisse date DEFAULT CURRENT_DATE,
    PRIMARY KEY (id_caisse),
    CONSTRAINT fk_client_caisse FOREIGN KEY (id_client)
        REFERENCES public.client (id_client)
        ON DELETE SET NULL
);

CREATE TABLE public.caisse_produit (
    id_caisse integer NOT NULL,
    reference_produit character varying(50) NOT NULL,
    quantite integer DEFAULT 1 NOT NULL,
    PRIMARY KEY (id_caisse, reference_produit),
    CONSTRAINT fk_caisse FOREIGN KEY (id_caisse)
        REFERENCES public.caisse (id_caisse)
        ON DELETE CASCADE,
    CONSTRAINT fk_produit_caisse FOREIGN KEY (reference_produit)
        REFERENCES public.produit (reference)
        ON DELETE CASCADE
);

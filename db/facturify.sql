--
-- PostgreSQL database dump
--

\restrict kvasKrAgqdNk3maAD3SmNbmUoHJzm4zW7F115w8Df7zENRmcg5tGg7toXxp0eb8

-- Dumped from database version 17.6
-- Dumped by pg_dump version 17.6

-- Started on 2025-10-27 20:23:30

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 218 (class 1259 OID 16402)
-- Name: caissier; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.caissier (
    id_caissier integer NOT NULL,
    nom character varying(50) NOT NULL,
    prenom character varying(50) NOT NULL
);


ALTER TABLE public.caissier OWNER TO postgres;

--
-- TOC entry 217 (class 1259 OID 16401)
-- Name: caissier_id_caissier_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.caissier_id_caissier_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.caissier_id_caissier_seq OWNER TO postgres;

--
-- TOC entry 4937 (class 0 OID 0)
-- Dependencies: 217
-- Name: caissier_id_caissier_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.caissier_id_caissier_seq OWNED BY public.caissier.id_caissier;


--
-- TOC entry 220 (class 1259 OID 16409)
-- Name: client; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.client (
    id_client integer NOT NULL,
    nom character varying(100) NOT NULL,
    siret character varying(14)
);


ALTER TABLE public.client OWNER TO postgres;

--
-- TOC entry 219 (class 1259 OID 16408)
-- Name: client_id_client_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.client_id_client_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.client_id_client_seq OWNER TO postgres;

--
-- TOC entry 4938 (class 0 OID 0)
-- Dependencies: 219
-- Name: client_id_client_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.client_id_client_seq OWNED BY public.client.id_client;


--
-- TOC entry 225 (class 1259 OID 16433)
-- Name: facture; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.facture (
    id_facture integer NOT NULL,
    date_facture date NOT NULL,
    somme_ttc numeric(10,2),
    prix_total numeric(10,2),
    id_caissier integer NOT NULL,
    id_client integer
);


ALTER TABLE public.facture OWNER TO postgres;

--
-- TOC entry 224 (class 1259 OID 16432)
-- Name: facture_id_facture_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.facture_id_facture_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.facture_id_facture_seq OWNER TO postgres;

--
-- TOC entry 4939 (class 0 OID 0)
-- Dependencies: 224
-- Name: facture_id_facture_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.facture_id_facture_seq OWNED BY public.facture.id_facture;


--
-- TOC entry 226 (class 1259 OID 16449)
-- Name: facture_produit; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.facture_produit (
    id_facture integer NOT NULL,
    reference_produit character varying(50) NOT NULL,
    quantite integer DEFAULT 1 NOT NULL
);


ALTER TABLE public.facture_produit OWNER TO postgres;

--
-- TOC entry 222 (class 1259 OID 16416)
-- Name: pointure; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.pointure (
    id_pointure integer NOT NULL,
    taille integer NOT NULL,
    quantite integer NOT NULL
);


ALTER TABLE public.pointure OWNER TO postgres;

--
-- TOC entry 221 (class 1259 OID 16415)
-- Name: pointure_id_pointure_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.pointure_id_pointure_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.pointure_id_pointure_seq OWNER TO postgres;

--
-- TOC entry 4940 (class 0 OID 0)
-- Dependencies: 221
-- Name: pointure_id_pointure_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.pointure_id_pointure_seq OWNED BY public.pointure.id_pointure;


--
-- TOC entry 223 (class 1259 OID 16422)
-- Name: produit; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.produit (
    reference character varying(10) NOT NULL,
    libelle character varying(100) NOT NULL,
    prix numeric(10,2) NOT NULL,
    id_pointure integer
);


ALTER TABLE public.produit OWNER TO postgres;

--
-- TOC entry 4765 (class 2604 OID 16405)
-- Name: caissier id_caissier; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.caissier ALTER COLUMN id_caissier SET DEFAULT nextval('public.caissier_id_caissier_seq'::regclass);


--
-- TOC entry 4766 (class 2604 OID 16412)
-- Name: client id_client; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.client ALTER COLUMN id_client SET DEFAULT nextval('public.client_id_client_seq'::regclass);


--
-- TOC entry 4768 (class 2604 OID 16436)
-- Name: facture id_facture; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.facture ALTER COLUMN id_facture SET DEFAULT nextval('public.facture_id_facture_seq'::regclass);


--
-- TOC entry 4767 (class 2604 OID 16419)
-- Name: pointure id_pointure; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pointure ALTER COLUMN id_pointure SET DEFAULT nextval('public.pointure_id_pointure_seq'::regclass);


--
-- TOC entry 4771 (class 2606 OID 16407)
-- Name: caissier caissier_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.caissier
    ADD CONSTRAINT caissier_pkey PRIMARY KEY (id_caissier);


--
-- TOC entry 4773 (class 2606 OID 16414)
-- Name: client client_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.client
    ADD CONSTRAINT client_pkey PRIMARY KEY (id_client);


--
-- TOC entry 4779 (class 2606 OID 16438)
-- Name: facture facture_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.facture
    ADD CONSTRAINT facture_pkey PRIMARY KEY (id_facture);


--
-- TOC entry 4781 (class 2606 OID 16454)
-- Name: facture_produit facture_produit_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.facture_produit
    ADD CONSTRAINT facture_produit_pkey PRIMARY KEY (id_facture, reference_produit);


--
-- TOC entry 4775 (class 2606 OID 16421)
-- Name: pointure pointure_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pointure
    ADD CONSTRAINT pointure_pkey PRIMARY KEY (id_pointure);


--
-- TOC entry 4777 (class 2606 OID 16426)
-- Name: produit produit_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.produit
    ADD CONSTRAINT produit_pkey PRIMARY KEY (reference);


--
-- TOC entry 4783 (class 2606 OID 16439)
-- Name: facture fk_caissier; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.facture
    ADD CONSTRAINT fk_caissier FOREIGN KEY (id_caissier) REFERENCES public.caissier(id_caissier) ON DELETE CASCADE;


--
-- TOC entry 4784 (class 2606 OID 16444)
-- Name: facture fk_client; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.facture
    ADD CONSTRAINT fk_client FOREIGN KEY (id_client) REFERENCES public.client(id_client) ON DELETE SET NULL;


--
-- TOC entry 4785 (class 2606 OID 16455)
-- Name: facture_produit fk_facture; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.facture_produit
    ADD CONSTRAINT fk_facture FOREIGN KEY (id_facture) REFERENCES public.facture(id_facture) ON DELETE CASCADE;


--
-- TOC entry 4782 (class 2606 OID 16427)
-- Name: produit fk_pointure; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.produit
    ADD CONSTRAINT fk_pointure FOREIGN KEY (id_pointure) REFERENCES public.pointure(id_pointure) ON DELETE SET NULL;


--
-- TOC entry 4786 (class 2606 OID 16460)
-- Name: facture_produit fk_produit; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.facture_produit
    ADD CONSTRAINT fk_produit FOREIGN KEY (reference_produit) REFERENCES public.produit(reference) ON DELETE CASCADE;


-- Completed on 2025-10-27 20:23:31

--
-- PostgreSQL database dump complete
--

\unrestrict kvasKrAgqdNk3maAD3SmNbmUoHJzm4zW7F115w8Df7zENRmcg5tGg7toXxp0eb8


package net.api.facturify.Model;

public class Produit {
    private int prix;
    private String nom;
    private String description;
    private String couleur ;
    private String libelle;
    private int id;

    public Produit(int prix, String nom, String description, String couleur, String libelle, int id) {
        this.prix = prix;
        this.nom = nom;
        this.description = description;
        this.couleur = couleur;
        this.libelle = libelle;
        this.id = id;

    }

    public int getPrix() {
        return prix;
    }

    public void setPrix(int prix) {
        this.prix = prix;
    }

    public String getNom() {
        return nom;

    }
    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;

    }
    public String getCouleur() {
        return couleur;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    @Override
    public String toString() {
        return "Le nom du produit est: "+this.nom +" de couleur: "+this.couleur +" de libelle: "+this.libelle+" et de description: "+this.description;
    }
}

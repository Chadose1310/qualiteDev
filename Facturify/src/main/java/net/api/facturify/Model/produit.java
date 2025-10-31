package net.api.facturify.Model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "produit")
public class produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reference")
    private String reference;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "prix")
    private double prix;

    @OneToMany(mappedBy = "produit")
    public List<caisseProduit> caisseProduit;

    public produit(String reference, String libelle, double prix) {
        this.reference = reference;
        this.libelle = libelle;
        this.prix = prix;
    }

    public List<caisseProduit> getCaisseProduit() {
        return caisseProduit;
    }

    public void setCaisseProduit(List<caisseProduit> caisseProduit) {
        this.caisseProduit = caisseProduit;
    }

    public produit() {
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    /*
    private int prix;
    private String nom;
    private String description;
    private String couleur ;
    private String libelle;
    private int id;
     */

    /*
    public produit(int prix, String nom, String description, String couleur, String libelle, int id) {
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
     */
}

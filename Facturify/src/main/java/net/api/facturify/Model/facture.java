package net.api.facturify.Model;

import jakarta.persistence.*;
import net.api.facturify.Enum.typePaiement;

@Entity
@Table(name = "facture")
public class facture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_facture")
    private int id;

    @Column(name = "date_facture")
    private String date;

    @Column(name = "somme_ttc")
    private Double somme_ttc;

    @Column(name = "prix_total")
    private Double prix_total;

    @ManyToOne
    @JoinColumn(name = "id_client")
    private client client;

    @OneToOne
    @JoinColumn(name = "id_caisse")
    private caisse caisse;

    public facture(int id, String date, Double somme_ttc, Double prix_total, client client, caisse caisse, int solde) {
        this.id = id;
        this.date = date;
        this.somme_ttc = somme_ttc;
        this.prix_total = prix_total;
        this.client = client;
        this.caisse = caisse;
        this.solde = solde;
    }

    public facture(client client, caisse caisse) {
        this.client = client;
        this.caisse = caisse;
    }

    private typePaiement type;
    private int solde;
    public facture(typePaiement type, int solde) {
        this.type = type;
        this.solde = solde;
    }

    public facture() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Double getSomme_ttc() {
        return somme_ttc;
    }

    public void setSomme_ttc(Double somme_ttc) {
        this.somme_ttc = somme_ttc;
    }

    public Double getPrix_total() {
        return prix_total;
    }

    public void setPrix_total(Double prix_total) {
        this.prix_total = prix_total;
    }

    public client getClient() {
        return client;
    }

    public void setClient(client client) {
        client = client;
    }

    public caisse getCaisse() {
        return caisse;
    }

    public void setCaisse(caisse caisse) {
        this.caisse = caisse;
    }

    public typePaiement getType() {
        return type;
    }

    public void setType(typePaiement type) {
        this.type = type;
    }

    public int getSolde() {
        return solde;
    }

    public void setSolde(int solde) {
        this.solde = solde;
    }

    /*
    public typePaiement getPaiement(){return this.type;}
    public void setPaiement(typePaiement type){this.type = type;}
    public int getSolde(){return this.solde;}
    */
}

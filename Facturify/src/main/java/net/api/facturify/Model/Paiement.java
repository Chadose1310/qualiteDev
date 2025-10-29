package net.api.facturify.Model;

import jakarta.persistence.*;
import net.api.facturify.Enum.typePaiement;

@Entity
@Table(name = "facture")
public class Paiement {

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

    @OneToOne
    @JoinColumn(name = "id_client")
    private anonymeClient Client;

    private typePaiement type;
    private int solde;
    public Paiement(typePaiement type, int solde) {
        this.type = type;
        this.solde = solde;
    }

    public Paiement() {

    }

    public typePaiement getPaiement(){return this.type;}
    public void setPaiement(typePaiement type){this.type = type;}
    public int getSolde(){return this.solde;}
}

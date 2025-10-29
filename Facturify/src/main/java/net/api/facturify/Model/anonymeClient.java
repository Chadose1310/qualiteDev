package net.api.facturify.Model;

import jakarta.persistence.*;
import net.api.facturify.Interface.Client;

@Entity
@Table(name = "client")
public class anonymeClient implements Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_client")
    private Integer id;

    @Column(name = "nom")
    private String nom;

    @Column(name = "siret")
    private String siret;

    @ManyToOne
    @JoinColumn(name = "id_panier")
    private Panier panier;

    @ManyToOne
    @JoinColumn(name = "id_facture")
    private Paiement paiement;

    public anonymeClient(Paiement paiement) {
         panier = new Panier();
         this.paiement = paiement;
    }

    public anonymeClient() {

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getSiret() {
        return siret;
    }

    public void setSiret(String siret) {
        this.siret = siret;
    }

    public void setPaiement(Paiement paiement) {
        this.paiement = paiement;
    }

    public void setPanier(Panier panier) {
        this.panier = panier;
    }

    @Override
    public Panier getPanier() {
        return this.panier;
    }


    @Override
    public Paiement getPaiement() {
        return this.paiement;
    }

    @Override
    public boolean isDeclared() {
        return false;
    }
}

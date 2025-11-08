package net.api.facturify.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "facture_produit")
public class factureProduit {

    @EmbeddedId
    private factureProduitId id;

    @MapsId("idfacture")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_facture", nullable = false, updatable = true)
    private facture facture;

    @MapsId("referenceProduit")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "reference_produit")
    private produit produit;

    @Column(name = "quantite")
    private int quantite;

    public factureProduitId getId() {
        return id;
    }

    public void setId(factureProduitId id) {
        this.id = id;
    }

    public facture getFacture() {
        return facture;
    }

    public void setFacture(facture facture) {
        this.facture = facture;
    }

    public produit getProduit() {
        return produit;
    }

    public void setProduit(produit produit) {
        this.produit = produit;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
}

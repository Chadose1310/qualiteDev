package net.api.facturify.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "panier_produit")
public class panierProduit {

    @EmbeddedId
    private panierProduitId id;

    @MapsId("idpanier")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_panier", nullable = false, updatable = true)
    private panier panier;

    @MapsId("referenceProduit")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "reference_produit")
    private produit produit;

    @Column(name = "quantite")
    private int quantite;


    public panierProduit() {}
    public panierProduitId getId() {
        return id;
    }

    public void setId(panierProduitId id) {
        this.id = id;
    }

    public panier getPanier() {
        return panier;
    }

    public void setPanier(panier panier) {
        this.panier = panier;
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

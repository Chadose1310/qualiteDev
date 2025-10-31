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


}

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
}

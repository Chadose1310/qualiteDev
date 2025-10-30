package net.api.facturify.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "caisse_produit")
public class caisseProduit {

    @EmbeddedId
    private caisseProduitId id;

    @MapsId("idCaisse")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_caisse", nullable = false, updatable = true)
    private caisse caisse;

    @MapsId("referenceProduit")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "reference_produit")
    private produit produit;

    @Column(name = "quantite")
    private int quantite;
}

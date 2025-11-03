package net.api.facturify.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class panierProduitId {

    @Column(name = "id_panier" , nullable = false)
    private long idpanier;

    @Column(name = "reference_produit", nullable = false, updatable = true)
    private long referenceProduit;

    public panierProduitId(Integer panierId, String refProduit) {
        this.idpanier = panierId;
        this.referenceProduit = Integer.parseInt(refProduit);
    }

    public panierProduitId() {

    }

    @Override
    public int hashCode() {
        return Objects.hash(idpanier, referenceProduit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        panierProduitId other = (panierProduitId) o;
        return Objects.equals(idpanier, other.idpanier) && Objects.equals(referenceProduit, other.referenceProduit);
    }
}

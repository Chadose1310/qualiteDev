package net.api.facturify.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class factureProduitId {

    @Column(name = "id_facture" , nullable = false)
    private long idfacture;

    @Column(name = "reference_produit", nullable = false, updatable = true)
    private String referenceProduit;

    @Override
    public int hashCode() {
        return Objects.hash(idfacture, referenceProduit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        factureProduitId other = (factureProduitId) o;
        return Objects.equals(idfacture, other.idfacture) && Objects.equals(referenceProduit, other.referenceProduit);
    }
}

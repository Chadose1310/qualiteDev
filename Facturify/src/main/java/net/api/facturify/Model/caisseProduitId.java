package net.api.facturify.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class caisseProduitId {

    @Column(name = "id_caisse" , nullable = false)
    private long idCaisse;

    @Column(name = "reference_produit", nullable = false, updatable = true)
    private String referenceProduit;

    @Override
    public int hashCode() {
        return Objects.hash(idCaisse, referenceProduit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        caisseProduitId other = (caisseProduitId) o;
        return Objects.equals(idCaisse, other.idCaisse) && Objects.equals(referenceProduit, other.referenceProduit);
    }
}

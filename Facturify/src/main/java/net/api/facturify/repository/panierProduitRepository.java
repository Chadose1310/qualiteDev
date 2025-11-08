package net.api.facturify.repository;

import net.api.facturify.Model.panierProduit;
import net.api.facturify.Model.panierProduitId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface panierProduitRepository extends JpaRepository<panierProduit, panierProduitId> {
    List<panierProduit> findByPanier_Id(Integer idPanier);


}

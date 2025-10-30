package net.api.facturify.repository;

import net.api.facturify.Model.panierProduit;
import net.api.facturify.Model.panierProduitId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface panierProduitRepository extends JpaRepository<panierProduit, panierProduitId> {
}

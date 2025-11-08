package net.api.facturify.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import net.api.facturify.Model.produit;

public interface produitRepository extends JpaRepository<produit, String> {
}

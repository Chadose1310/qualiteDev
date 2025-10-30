package net.api.facturify.repository;

import net.api.facturify.Model.panier;
import org.springframework.data.jpa.repository.JpaRepository;


public interface panierRepository extends JpaRepository<panier,Integer> {
}

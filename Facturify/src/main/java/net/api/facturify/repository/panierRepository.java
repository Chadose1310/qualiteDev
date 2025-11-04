package net.api.facturify.repository;

import net.api.facturify.Model.panier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface panierRepository extends JpaRepository<panier,Integer> {
    Optional<panier> findByIdClient(Integer id_client);

}

package net.api.facturify.repository;

import net.api.facturify.Model.facture;
import org.springframework.data.jpa.repository.JpaRepository;

public interface factureRepository extends JpaRepository<facture,Integer> {
}

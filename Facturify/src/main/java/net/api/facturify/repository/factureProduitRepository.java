package net.api.facturify.repository;

import net.api.facturify.Model.caisseProduit;
import net.api.facturify.Model.factureProduitId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface factureProduitRepository extends JpaRepository<caisseProduit, factureProduitId> {
}

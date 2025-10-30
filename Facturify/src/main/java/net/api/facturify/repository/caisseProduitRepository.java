package net.api.facturify.repository;

import net.api.facturify.Model.caisseProduit;
import net.api.facturify.Model.caisseProduitId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface caisseProduitRepository extends JpaRepository<caisseProduit, caisseProduitId> {
}

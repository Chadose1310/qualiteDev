package net.api.facturify.repository;

import net.api.facturify.Model.anonymeClient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface clientRepository extends JpaRepository<anonymeClient, Integer> {
}

package net.api.facturify.repository;

import net.api.facturify.Model.client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface clientRepository extends JpaRepository<client, Integer> {
}

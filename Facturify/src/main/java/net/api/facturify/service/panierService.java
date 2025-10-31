package net.api.facturify.service;

import net.api.facturify.Model.panier;
import net.api.facturify.repository.panierRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class panierService {

    private final panierRepository panierRepository;

    public panierService(panierRepository panierRepository) {
        this.panierRepository = panierRepository;
    }

    public List<panier> getAllpaniers() {
        return panierRepository.findAll();
    }

    public panier getpanierById(Integer id) {
        return panierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Panier non trouvé avec id " + id));
    }

    public panier createpanier(panier panier) {
        return panierRepository.save(panier);
    }

    public panier updatepanier(Integer id, panier newpanier) {
        return panierRepository.findById(id)
                .map(existing -> {
                    existing.setId(newpanier.getId());
                    return panierRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("panier non trouvé avec id " + id));
    }

    public void deletepanier(Integer id) {
        panierRepository.deleteById(id);
    }
}

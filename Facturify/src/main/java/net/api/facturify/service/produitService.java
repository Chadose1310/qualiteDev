package net.api.facturify.service;

import net.api.facturify.Model.produit;
import net.api.facturify.repository.caisseRepository;
import net.api.facturify.repository.factureRepository;
import net.api.facturify.repository.produitRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class produitService {

    private final produitRepository produitRepository;
    private final caisseRepository caisseRepository;
    private final factureRepository factureRepository;

    public produitService(produitRepository produitRepository, caisseRepository caisseRepository, factureRepository factureRepository) {
        this.produitRepository = produitRepository;
        this.caisseRepository = caisseRepository;
        this.factureRepository = factureRepository;
    }

    public List<produit> getAllproduits() {
        return produitRepository.findAll();
    }

    public produit getproduitById(String id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec id " + id));
    }

    public produit createproduit(produit produit) {
        return produitRepository.save(produit);
    }

    public produit updateproduit(String id, produit newproduit) {
        return produitRepository.findById(id)
                .map(existing -> {
                    existing.setLibelle(newproduit.getLibelle());
                    existing.setReference(newproduit.getReference());
                    existing.setPrix(newproduit.getPrix());
                    return produitRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("produit non trouvé avec id " + id));
    }

    public void deleteproduit(String id) {
        produitRepository.deleteById(id);
    }
}

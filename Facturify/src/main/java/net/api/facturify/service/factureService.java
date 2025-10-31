package net.api.facturify.service;

import net.api.facturify.Model.facture;
import net.api.facturify.repository.factureRepository;
import net.api.facturify.repository.produitRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class factureService {

    private final factureRepository factureRepository;
    private final produitRepository produitRepository;

    public factureService(factureRepository factureRepository, produitRepository produitRepository) {
        this.factureRepository = factureRepository;
        this.produitRepository = produitRepository;
    }

    public List<facture> getAllfactures() {
        return factureRepository.findAll();
    }

    public facture getfactureById(Integer id) {
        return factureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facture non trouvé avec id " + id));
    }

    public facture createfacture(facture facture) {
        return factureRepository.save(facture);
    }

    public facture updatefacture(Integer id, facture newfacture) {
        return factureRepository.findById(id)
                .map(existing -> {
                    existing.setId(newfacture.getId());
                    existing.setClient(newfacture.getClient());
                    existing.setCaisse(newfacture.getCaisse());
                    existing.setDate(newfacture.getDate());
                    existing.setPrix_total(newfacture.getPrix_total());
                    existing.setSomme_ttc(newfacture.getSomme_ttc());
                    return factureRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("facture non trouvé avec id " + id));
    }

    public void deletefacture(Integer id) {
        factureRepository.deleteById(id);
    }
}

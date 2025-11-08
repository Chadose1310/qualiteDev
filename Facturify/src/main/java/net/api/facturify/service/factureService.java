package net.api.facturify.service;

import net.api.facturify.Model.*;
import net.api.facturify.dto.TotalDetail;
import net.api.facturify.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class factureService {

    private final factureRepository factureRepository;
    private final produitRepository produitRepository;
    private final panierRepository panierRepository;
    private final caisseService caisseService;
    private final panierService panierService;
    private final clientRepository clientRepository;
    private final factureProduitRepository  factureProduitRepository;

    public factureService(factureRepository factureRepository, produitRepository produitRepository, panierRepository panierRepository, caisseService caisseService, panierService panierService, clientRepository clientRepository, factureProduitRepository factureProduitRepository) {
        this.factureRepository = factureRepository;
        this.produitRepository = produitRepository;
        this.panierRepository = panierRepository;

        this.caisseService = caisseService;
        this.panierService = panierService;
        this.clientRepository = clientRepository;
        this.factureProduitRepository = factureProduitRepository;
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
                    return factureRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("panier non trouvé avec id " + id));
    }

    public void deletefacture(Integer id) {
        factureRepository.deleteById(id);
    }

    public facture createFromPanier(Integer panierId) {
        List<panierProduit> panierProduits = panierService.getPanierProduits(panierId);
        if (panierProduits.isEmpty()) {
            throw new IllegalArgumentException("Votre panier est vide ou inexistant");
        }

        panier panier = panierService.getpanierById(panierId);
        client client = clientRepository.findById(panier.getId_client())
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable"));

        TotalDetail price = caisseService.calculerTotalPanier(panierId);

        facture facture = new facture();
        facture.setClient(client);
        facture.setCreatedAt(LocalDate.now());
        facture.initialize(price.getTotalHt(), price.getTotalTva(), price.getTotalTtc());

        ajouterProduitDansFacture(facture, panierProduits);

        return factureRepository.save(facture);
    }
    private void ajouterProduitDansFacture(facture facture, List<panierProduit> panierProduits) {
        for (panierProduit panier : panierProduits) {
            factureProduit fp=new factureProduit();
            fp.setProduit(panier.getProduit());
            fp.setFacture(facture);
            fp.setQuantite(panier.getQuantite());
            factureProduitRepository.save(fp);
        }
    }

}

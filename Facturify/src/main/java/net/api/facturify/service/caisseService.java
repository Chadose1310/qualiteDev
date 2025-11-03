package net.api.facturify.service;

import net.api.facturify.Model.caisse;
import net.api.facturify.Model.panier;
import net.api.facturify.Model.panierProduit;
import net.api.facturify.Model.produit;
import net.api.facturify.dto.TotalDetail;
import net.api.facturify.repository.caisseProduitRepository;
import net.api.facturify.repository.caisseRepository;
import net.api.facturify.repository.panierProduitRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;

@Service
public class caisseService {

    private final caisseRepository caisseRepository;
    private final caisseProduitRepository caisseProduitRepository;
    private final panierService panierService;
    private final panierProduitRepository panierProduitRepository;


    public caisseService(caisseRepository caisseRepository, caisseProduitRepository caisseProduitRepository, panierService panierService, panierProduitRepository panierProduitRepository) {
        this.caisseRepository = caisseRepository;
        this.caisseProduitRepository = caisseProduitRepository;
        this.panierService = panierService;
        this.panierProduitRepository = panierProduitRepository;
    }

    public List<caisse> getAllCaisse() {
        return caisseRepository.findAll();
    }

    public caisse getCaissetById(Integer id) {
        return caisseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Caisse non trouvé avec id " + id));
    }

    public caisse createCaisse(caisse caisse) {
        return caisseRepository.save(caisse);
    }

    public caisse updateCaisse(Integer id, caisse newCaisse) {
        return caisseRepository.findById(id)
                .map(existing -> {
                    existing.setIdCaisse(newCaisse.getIdCaisse());
                    existing.setIdClient(newCaisse.getIdClient());
                    return caisseRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Client non trouvé avec id " + id));
    }

    public void deleteCaisse(Integer id) {
        caisseRepository.deleteById(id);
    }

    public panier getPanierByClientId(Integer id) {
        panier panier = panierService.getPanierByClientId(id);
        return panier;
    }
    public List<panierProduit> scanProduitsClient(Integer idClient) {
        panier panier = panierService.getPanierByClientId(idClient);
        return panierService.getPanierProduits(panier.getId()); // méthode à implémenter si pas encore faite
    }

    public TotalDetail calculerTotalPanier(Integer clientId) {
        List<panierProduit> produits = scanProduitsClient(clientId);

        BigDecimal totalHt = BigDecimal.ZERO;
        BigDecimal tvaRate = new BigDecimal("0.20"); // 20% TVA
        for (panierProduit pp : produits) {
            BigDecimal prixUnitaire = BigDecimal.valueOf(pp.getProduit().getPrix());
            BigDecimal quantite = BigDecimal.valueOf(pp.getQuantite());
            totalHt = totalHt.add(prixUnitaire.multiply(quantite));
        }

        BigDecimal totalTva = totalHt.multiply(tvaRate).setScale(2, RoundingMode.HALF_UP);
        BigDecimal totalTtc = totalHt.add(totalTva);

        return new TotalDetail(totalHt, totalTva, totalTtc);
    }




}

package net.api.facturify.service;

import jakarta.transaction.Transactional;
import net.api.facturify.Interface.Client;
import net.api.facturify.Model.*;
import net.api.facturify.repository.clientRepository;
import net.api.facturify.repository.panierProduitRepository;
import net.api.facturify.repository.panierRepository;
import net.api.facturify.repository.produitRepository;
import org.springframework.stereotype.Service;
import org.yaml.snakeyaml.tokens.Token;

import java.util.List;
import java.util.Optional;

@Service
public class panierService {

    private final panierRepository panierRepository;
    private final clientRepository clientRepository;
    private final produitRepository produitRepository;
    private final panierProduitRepository panierProduitRepository;

    public panierService(panierRepository panierRepository, clientRepository clientRepository, produitRepository produitRepository, panierProduitRepository panierProduitRepository) {
        this.panierRepository = panierRepository;
        this.clientRepository = clientRepository;
        this.produitRepository = produitRepository;
        this.panierProduitRepository = panierProduitRepository;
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
    @Transactional
    public Integer start(Integer clientId){
        panier panier=new panier();
        if (!clientRepository.existsById(clientId)) {
            throw new IllegalArgumentException("L id en parametre n'appartient a aucun client: " + clientId);
        }
        panier.setId_client(clientId);
        panier=createpanier(panier);
        return panier.getId();
    }

    @Transactional
    public void addItem(Integer panierId, String refProduit, int quantite) {
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité doit être strictement positive");
        }

        panier panier = panierRepository.findById(panierId)
                .orElseThrow(() -> new IllegalArgumentException("Aucun panier avec l'id " + panierId));

        produit produit = produitRepository.findById(refProduit)
                .orElseThrow(() -> new IllegalArgumentException("Aucun produit avec la référence " + refProduit));

        panierProduitId id = new panierProduitId(panierId, refProduit);

        Optional<panierProduit> existing = panierProduitRepository.findById(id);

        if (existing.isPresent()) {
            panierProduit current = existing.get();
            current.setQuantite(current.getQuantite() + quantite);
            panierProduitRepository.save(current);
        } else {
            panierProduit nouveau = new panierProduit();
            nouveau.setId(id);
            nouveau.setPanier(panier);
            nouveau.setProduit(produit);
            nouveau.setQuantite(quantite);
            panierProduitRepository.save(nouveau);
        }
    }
    public panier getPanierByClientId(Integer idClient) {
        return panierRepository.findByIdClient(idClient)
                .orElseThrow(() -> new RuntimeException("Aucun panier trouvé pour le client " + idClient));
    }
    public List<produit> getProduitsInPanier(Integer idPanier) {
        List<panierProduit> liens = panierProduitRepository.findByPanier_Id(idPanier);
        return liens.stream()
                .map(panierProduit::getProduit).toList();
    }


    public List<panierProduit> getPanierProduits(Integer panierId) {
            return panierProduitRepository.findByPanier_Id(panierId);


    }

    public void clearPanier(Integer idPanier) {
        if (!panierRepository.existsById(idPanier)) {
            throw new IllegalArgumentException("Le panier n'existe pas");
        }
        List<panierProduit> produits = panierProduitRepository.findByPanier_Id(idPanier);
        panierProduitRepository.deleteAll(produits);
    }

}

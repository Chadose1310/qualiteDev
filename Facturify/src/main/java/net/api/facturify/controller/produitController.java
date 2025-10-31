package net.api.facturify.controller;

import net.api.facturify.Model.panier;
import net.api.facturify.Model.produit;
import net.api.facturify.service.produitService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produits")
public class produitController {

    private final produitService produitService;

    public produitController(produitService produitService) {
        this.produitService = produitService;
    }

    // 🔹 Récupérer tous les produits
    @GetMapping
    public List<produit> getAllproduits() {
        return produitService.getAllproduits();
    }

    // 🔹 Récupérer un produit par ID
    @GetMapping("/{id}")
    public ResponseEntity<produit> getproduitById(@PathVariable String id) {
        try {
            produit produit = produitService.getproduitById(id);
            return ResponseEntity.ok().body(produit);
        } catch(RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    // 🔹 Créer un produit
    @PostMapping
    public produit createproduit(@RequestBody produit produit) {
        return produitService.createproduit(produit);
    }

    // 🔹 Mettre à jour un produit
    @PutMapping("/{id}")
    public ResponseEntity<produit> updateproduit(@PathVariable String id, @RequestBody produit newproduit) {
        try {
            return ResponseEntity.ok(produitService.updateproduit(id, newproduit));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 🔹 Supprimer un produit
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteproduit(@PathVariable String id) {
        produitService.deleteproduit(id);
        return ResponseEntity.noContent().build();
    }
}

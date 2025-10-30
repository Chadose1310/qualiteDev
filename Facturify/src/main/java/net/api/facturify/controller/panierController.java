package net.api.facturify.controller;

import net.api.facturify.Model.panier;
import net.api.facturify.service.panierService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/paniers")
public class panierController {

    private final panierService panierService;

    public panierController(panierService panierService) {
        this.panierService = panierService;
    }

    // 🔹 Récupérer tous les paniers
    @GetMapping
    public List<panier> getAllpaniers() {
        return panierService.getAllpaniers();
    }

    // 🔹 Récupérer un panier par ID
    @GetMapping("/{id}")
    public ResponseEntity<panier> getPanierById(@PathVariable Integer id) {
        return panierService.getpanierById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔹 Créer un panier
    @PostMapping
    public panier createpanier(@RequestBody panier panier) {
        return panierService.createpanier(panier);
    }

    // 🔹 Mettre à jour un panier
    @PutMapping("/{id}")
    public ResponseEntity<panier> updatepanier(@PathVariable Integer id, @RequestBody panier newpanier) {
        try {
            return ResponseEntity.ok(panierService.updatepanier(id, newpanier));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 🔹 Supprimer un panier
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletepanier(@PathVariable Integer id) {
        panierService.deletepanier(id);
        return ResponseEntity.noContent().build();
    }
}

package net.api.facturify.controller;

import net.api.facturify.Model.facture;
import net.api.facturify.service.factureService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/factures")
public class factureController {

    private final factureService factureService;

    public factureController(factureService factureService) {
        this.factureService = factureService;
    }

    // 🔹 Récupérer tous les factures
    @GetMapping
    public List<facture> getAllfactures() {
        return factureService.getAllfactures();
    }

    // 🔹 Récupérer un facture par ID
    @GetMapping("/{id}")
    public ResponseEntity<facture> getfactureById(@PathVariable Integer id) {
        return factureService.getfactureById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔹 Créer un facture
    @PostMapping
    public facture createfacture(@RequestBody facture facture) {
        return factureService.createfacture(facture);
    }

    // 🔹 Mettre à jour un facture
    @PutMapping("/{id}")
    public ResponseEntity<facture> updatefacture(@PathVariable Integer id, @RequestBody facture newfacture) {
        try {
            return ResponseEntity.ok(factureService.updatefacture(id, newfacture));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 🔹 Supprimer un facture
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletefacture(@PathVariable Integer id) {
        factureService.deletefacture(id);
        return ResponseEntity.noContent().build();
    }
}

package net.api.facturify.controller;

import net.api.facturify.Model.caisse;
import net.api.facturify.Model.client;
import net.api.facturify.service.caisseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/caisses")
public class caisseController {

    private final caisseService caisseService;

    public caisseController(caisseService caisseService) {
        this.caisseService = caisseService;
    }

    // 🔹 Récupérer tous les caisses
    @GetMapping
    public List<caisse> getAllcaisses() {
        return caisseService.getAllCaisse();
    }

    // 🔹 Récupérer un caisse par ID
    @GetMapping("/{id}")
    public ResponseEntity<caisse> getcaisseById(@PathVariable Integer id) {
        try {
            caisse caisse = caisseService.getCaissetById(id);
            return ResponseEntity.ok().body(caisse);
        } catch(RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    // 🔹 Créer un caisse
    @PostMapping
    public caisse createcaisse(@RequestBody caisse caisse) {
        return caisseService.createCaisse(caisse);
    }

    // 🔹 Mettre à jour un caisse
    @PutMapping("/{id}")
    public ResponseEntity<caisse> updatecaisse(@PathVariable Integer id, @RequestBody caisse newcaisse) {
        try {
            return ResponseEntity.ok(caisseService.updateCaisse(id, newcaisse));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 🔹 Supprimer un caisse
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletecaisse(@PathVariable Integer id) {
        caisseService.deleteCaisse(id);
        return ResponseEntity.noContent().build();
    }
}

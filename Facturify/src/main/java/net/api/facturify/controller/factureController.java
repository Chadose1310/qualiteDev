package net.api.facturify.controller;

import net.api.facturify.Model.caisse;
import net.api.facturify.Model.client;
import net.api.facturify.Model.facture;
import net.api.facturify.Model.panier;
import net.api.facturify.service.caisseService;
import net.api.facturify.service.clientService;
import net.api.facturify.service.factureService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/factures")
public class factureController {

    private final factureService factureService;
    private final clientService clientService;
    private final caisseService caisseService;

    public factureController(factureService factureService, clientService clientService, caisseService caisseService) {
        this.factureService = factureService;
        this.clientService = clientService;
        this.caisseService = caisseService;
    }

    // 🔹 Récupérer tous les factures
    @GetMapping
    public List<facture> getAllfactures() {
        return factureService.getAllfactures();
    }

    // 🔹 Récupérer un facture par ID
    @GetMapping("/{id}")
    public ResponseEntity<facture> getfactureById(@PathVariable Integer id) {
        try {
            facture facture = factureService.getfactureById(id);
            return ResponseEntity.ok().body(facture);
        } catch(RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    // 🔹 Créer un facture
    @PostMapping("/facture/{clientid}")
    public facture createfacture(@PathVariable Integer clientid) {
        try{
            caisse caisse  = new caisse();
            caisseService.createCaisse(caisse);
            client client = clientService.getClientById(clientid);
            facture facture = new facture();
            facture.setClient( client );
            facture.setCaisse( caisse );
            return factureService.createfacture(facture);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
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

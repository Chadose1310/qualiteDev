package net.api.facturify.controller;

import net.api.facturify.Model.client;
import net.api.facturify.service.clientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class clientController {

    private final clientService clientService;

    public clientController(clientService clientService) {
        this.clientService = clientService;
    }

    // 🔹 Récupérer tous les clients
    @GetMapping
    public List<client> getAllClients() {
        return clientService.getAllClients();
    }

    // 🔹 Récupérer un client par ID
    @GetMapping("/{id}")
    public ResponseEntity<client> getClientById(@PathVariable Integer id) {
        try {
            client client = clientService.getClientById(id);
            return ResponseEntity.ok().body(client);
        } catch(RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    // 🔹 Créer un client
    @PostMapping
    public client createClient(@RequestBody client client) {
        return clientService.createClient(client);
    }

    // 🔹 Mettre à jour un client
    @PutMapping("/{id}")
    public ResponseEntity<client> updateClient(@PathVariable Integer id, @RequestBody client newClient) {
        try {
            return ResponseEntity.ok(clientService.updateClient(id, newClient));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 🔹 Supprimer un client
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Integer id) {
        clientService.deleteClient(id);
        return ResponseEntity.noContent().build();
    }
}

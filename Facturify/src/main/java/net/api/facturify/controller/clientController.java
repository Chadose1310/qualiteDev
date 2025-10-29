package net.api.facturify.controller;

import net.api.facturify.Model.anonymeClient;
import net.api.facturify.service.clientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class clientController {

    private final clientService clientService;

    public clientController(clientService clientService) {
        this.clientService = clientService;
    }

    // 🔹 Récupérer tous les clients
    @GetMapping
    public List<anonymeClient> getAllClients() {
        return clientService.getAllClients();
    }

    // 🔹 Récupérer un client par ID
    @GetMapping("/{id}")
    public ResponseEntity<anonymeClient> getClientById(@PathVariable Integer id) {
        return clientService.getClientById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔹 Créer un client
    @PostMapping
    public anonymeClient createClient(@RequestBody anonymeClient client) {
        return clientService.createClient(client);
    }

    // 🔹 Mettre à jour un client
    @PutMapping("/{id}")
    public ResponseEntity<anonymeClient> updateClient(@PathVariable Integer id, @RequestBody anonymeClient newClient) {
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

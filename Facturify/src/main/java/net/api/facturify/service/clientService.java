package net.api.facturify.service;

import net.api.facturify.Model.anonymeClient;
import net.api.facturify.repository.clientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class clientService {

    private final clientRepository clientRepository;

    public clientService(clientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<anonymeClient> getAllClients() {
        return clientRepository.findAll();
    }

    public Optional<anonymeClient> getClientById(Integer id) {
        return clientRepository.findById(id);
    }

    public anonymeClient createClient(anonymeClient client) {
        return clientRepository.save(client);
    }

    public anonymeClient updateClient(Integer id, anonymeClient newClient) {
        return clientRepository.findById(id)
                .map(existing -> {
                    existing.setNom(newClient.getNom());
                    existing.setSiret(newClient.getSiret());
                    return clientRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Client non trouvé avec id " + id));
    }

    public void deleteClient(Integer id) {
        clientRepository.deleteById(id);
    }
}

package net.api.facturify.service;

import net.api.facturify.Model.caisse;
import net.api.facturify.repository.caisseProduitRepository;
import net.api.facturify.repository.caisseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class caisseService {

    private final caisseRepository caisseRepository;
    private final caisseProduitRepository caisseProduitRepository;

    public caisseService(caisseRepository caisseRepository, caisseProduitRepository caisseProduitRepository) {
        this.caisseRepository = caisseRepository;
        this.caisseProduitRepository = caisseProduitRepository;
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
}

package tn.esprit.autoloc.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.repository.IPaiementRepository;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/paiements")
public class PaiementRestController {

    @Autowired
    private IPaiementRepository paiementRepository;

    @PostMapping
    public Paiement add(@RequestBody Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @PutMapping
    public Paiement update(@RequestBody Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @GetMapping("/{id}")
    public Paiement get(@PathVariable Long id) {
        return paiementRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Paiement introuvable, id=" + id));
    }

    @GetMapping
    public List<Paiement> getAll() {
        return paiementRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        paiementRepository.deleteById(id);
    }
}

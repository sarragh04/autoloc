package tn.esprit.autoloc.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.repository.IContratRepository;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/contrats")
public class ContratRestController {

    @Autowired
    private IContratRepository contratRepository;

    @PostMapping
    public Contrat add(@RequestBody Contrat contrat) {
        return contratRepository.save(contrat);
    }

    @PutMapping
    public Contrat update(@RequestBody Contrat contrat) {
        return contratRepository.save(contrat);
    }

    @GetMapping("/{id}")
    public Contrat get(@PathVariable Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Contrat introuvable, id=" + id));
    }

    @GetMapping
    public List<Contrat> getAll() {
        return contratRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        contratRepository.deleteById(id);
    }
}

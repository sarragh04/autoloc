package tn.esprit.autoloc.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.IAgenceRepository;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/agences")
public class AgenceRestController {

    @Autowired
    private IAgenceRepository agenceRepository;

    @PostMapping
    public Agence add(@RequestBody Agence agence) {
        return agenceRepository.save(agence);
    }

    @PutMapping
    public Agence update(@RequestBody Agence agence) {
        return agenceRepository.save(agence);
    }

    @GetMapping("/{id}")
    public Agence get(@PathVariable Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Agence introuvable, id=" + id));
    }

    @GetMapping
    public List<Agence> getAll() {
        return agenceRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        agenceRepository.deleteById(id);
    }
}

package tn.esprit.autoloc.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.repository.IEquipementRepository;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/equipements")
public class EquipementRestController {

    @Autowired
    private IEquipementRepository equipementRepository;

    @PostMapping
    public Equipement add(@RequestBody Equipement equipement) {
        return equipementRepository.save(equipement);
    }

    @PutMapping
    public Equipement update(@RequestBody Equipement equipement) {
        return equipementRepository.save(equipement);
    }

    @GetMapping("/{id}")
    public Equipement get(@PathVariable Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Equipement introuvable, id=" + id));
    }

    @GetMapping
    public List<Equipement> getAll() {
        return equipementRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        equipementRepository.deleteById(id);
    }
}

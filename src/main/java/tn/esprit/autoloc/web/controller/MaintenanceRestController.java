package tn.esprit.autoloc.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.repository.IMaintenanceRepository;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/maintenances")
public class MaintenanceRestController {

    @Autowired
    private IMaintenanceRepository maintenanceRepository;

    @PostMapping
    public Maintenance add(@RequestBody Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @PutMapping
    public Maintenance update(@RequestBody Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @GetMapping("/{id}")
    public Maintenance get(@PathVariable Long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Maintenance introuvable, id=" + id));
    }

    @GetMapping
    public List<Maintenance> getAll() {
        return maintenanceRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        maintenanceRepository.deleteById(id);
    }
}

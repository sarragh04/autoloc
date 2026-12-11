package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeRestController {

    @Autowired
    private IVehiculeService vehiculeService;

    @PostMapping
    public Vehicule add(@Valid @RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }

    @PutMapping
    public Vehicule update(@Valid @RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @GetMapping("/{id}")
    public Vehicule get(@PathVariable Long id) {
        return vehiculeService.retrieveVehicule(id);
    }

    @GetMapping
    public List<Vehicule> getAll() {
        return vehiculeService.retrieveAllVehicules();
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        vehiculeService.removeVehicule(id);
    }

    @GetMapping("/disponibles")
    public List<Vehicule> disponibles() {
        return vehiculeService.retrieveVehiculesDisponibles();
    }

    /** Ex : GET /api/vehicules/5/cout?jours=10&type=LONGUE_DUREE */
    @GetMapping("/{id}/cout")
    public BigDecimal cout(@PathVariable Long id,
                           @RequestParam long jours,
                           @RequestParam(defaultValue = "STANDARD") String type) {
        return vehiculeService.calculerCoutLocation(id, jours, type);
    }
}

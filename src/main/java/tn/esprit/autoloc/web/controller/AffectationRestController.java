package tn.esprit.autoloc.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IAffectationService;

/** Endpoints d'affectation / desaffectation (chapitre 9). */
@RestController
@RequestMapping("/api/affectations")
public class AffectationRestController {

    @Autowired
    private IAffectationService affectationService;

    @PutMapping("/vehicule/{idVehicule}/agence/{idAgence}")
    public void affecterVehiculeAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        affectationService.affecterVehiculeAgence(idVehicule, idAgence);
    }

    @DeleteMapping("/vehicule/{idVehicule}/agence")
    public void desaffecterVehiculeAgence(@PathVariable Long idVehicule) {
        affectationService.desaffecterVehiculeAgence(idVehicule);
    }

    @PutMapping("/employe/{idEmploye}/agence/{idAgence}")
    public void affecterEmployeAgence(@PathVariable Long idEmploye, @PathVariable Long idAgence) {
        affectationService.affecterEmployeAgence(idEmploye, idAgence);
    }

    @DeleteMapping("/employe/{idEmploye}/agence")
    public void desaffecterEmployeAgence(@PathVariable Long idEmploye) {
        affectationService.desaffecterEmployeAgence(idEmploye);
    }

    @PutMapping("/equipement/{idEquipement}/vehicule/{idVehicule}")
    public void affecterEquipementVehicule(@PathVariable Long idEquipement, @PathVariable Long idVehicule) {
        affectationService.affecterEquipementVehicule(idEquipement, idVehicule);
    }

    @DeleteMapping("/equipement/{idEquipement}/vehicule/{idVehicule}")
    public void desaffecterEquipementVehicule(@PathVariable Long idEquipement, @PathVariable Long idVehicule) {
        affectationService.desaffecterEquipementVehicule(idEquipement, idVehicule);
    }

    @PutMapping("/contrat/{idContrat}/reservation/{idReservation}")
    public void affecterContratReservation(@PathVariable Long idContrat, @PathVariable Long idReservation) {
        affectationService.affecterContratReservation(idContrat, idReservation);
    }
}

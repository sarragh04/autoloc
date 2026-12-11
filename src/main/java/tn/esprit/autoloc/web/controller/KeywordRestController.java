package tn.esprit.autoloc.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IKeywordService;

import java.math.BigDecimal;
import java.util.List;

/** Expose les recherches par KEYWORDS (chapitre 8). */
@RestController
@RequestMapping("/api/keyword")
public class KeywordRestController {

    @Autowired
    private IKeywordService keywordService;

    @GetMapping("/vehicules/statut/{statut}")
    public List<Vehicule> vehiculesParStatut(@PathVariable StatutVehicule statut) {
        return keywordService.vehiculesParStatut(statut);
    }

    @GetMapping("/vehicules/categorie/{categorie}")
    public List<Vehicule> vehiculesParCategorie(@PathVariable CategorieVehicule categorie) {
        return keywordService.vehiculesParCategorie(categorie);
    }

    @GetMapping("/vehicules/marque")
    public List<Vehicule> parMarque(@RequestParam String marque) {
        return keywordService.rechercherVehiculesParMarque(marque);
    }

    @GetMapping("/vehicules/tarif-max")
    public List<Vehicule> moinsChersQue(@RequestParam BigDecimal max) {
        return keywordService.vehiculesMoinsChersQue(max);
    }

    @GetMapping("/vehicules/statut/{statut}/count")
    public long nombreParStatut(@PathVariable StatutVehicule statut) {
        return keywordService.nombreVehiculesParStatut(statut);
    }

    @GetMapping("/reservations/client/{idClient}")
    public List<Reservation> reservationsParClient(@PathVariable Long idClient) {
        return keywordService.reservationsParClient(idClient);
    }

    @GetMapping("/reservations/email")
    public List<Reservation> reservationsParEmail(@RequestParam String email) {
        return keywordService.reservationsParEmailClient(email);
    }
}

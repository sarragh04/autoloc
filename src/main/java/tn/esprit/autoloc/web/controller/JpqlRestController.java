package tn.esprit.autoloc.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IJpqlService;

import java.util.List;

/** Expose les requetes JPQL (@Query) de l'atelier JPQL (chapitre 12). */
@RestController
@RequestMapping("/api/jpql")
public class JpqlRestController {

    @Autowired
    private IJpqlService jpqlService;

    @GetMapping("/vehicules/agence/{idAgence}")
    public List<Vehicule> vehiculesParAgence(@PathVariable Long idAgence) {
        return jpqlService.vehiculesParAgence(idAgence);
    }

    @GetMapping("/vehicules/count-par-agence")
    public List<Object[]> nombreVehiculesParAgence() {
        return jpqlService.nombreVehiculesParAgence();
    }

    @GetMapping("/reservations/client/{idClient}")
    public List<Reservation> reservationsParClient(@PathVariable Long idClient) {
        return jpqlService.reservationsParClient(idClient);
    }

    @GetMapping("/reservations/count-par-client")
    public List<Object[]> nombreReservationsParClient() {
        return jpqlService.nombreReservationsParClient();
    }
}

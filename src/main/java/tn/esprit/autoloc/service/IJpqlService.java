package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

/** Expose les requetes JPQL (@Query) de l'atelier JPQL (chapitre 12). */
public interface IJpqlService {

    List<Vehicule> vehiculesParAgence(Long idAgence);

    /** Chaque Object[] = [idAgence, nombreDeVehicules]. */
    List<Object[]> nombreVehiculesParAgence();

    List<Reservation> reservationsParClient(Long idClient);

    /** Chaque Object[] = [idClient, nombreDeReservations]. */
    List<Object[]> nombreReservationsParClient();
}

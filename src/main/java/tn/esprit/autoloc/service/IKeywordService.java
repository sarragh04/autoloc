package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

/** Expose les recherches basees sur les KEYWORDS (chapitre 8). */
public interface IKeywordService {

    List<Vehicule> vehiculesParStatut(StatutVehicule statut);

    List<Vehicule> vehiculesParCategorie(CategorieVehicule categorie);

    List<Vehicule> rechercherVehiculesParMarque(String marque);

    List<Vehicule> vehiculesMoinsChersQue(BigDecimal max);

    long nombreVehiculesParStatut(StatutVehicule statut);

    List<Reservation> reservationsParClient(Long idClient);

    List<Reservation> reservationsParEmailClient(String email);
}

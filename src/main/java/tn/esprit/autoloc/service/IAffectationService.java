package tn.esprit.autoloc.service;

/**
 * Affectation / Desaffectation entre entites (chapitre 9).
 * Regle : l'operation se fait TOUJOURS sur le cote proprietaire de la relation
 * (celui qui porte la cle etrangere), et dans une transaction (@Transactional).
 */
public interface IAffectationService {

    // Vehicule *--1 Agence  (owner = Vehicule.agence)
    void affecterVehiculeAgence(Long idVehicule, Long idAgence);

    void desaffecterVehiculeAgence(Long idVehicule);

    // Employe *--1 Agence  (owner = Employe.agence)
    void affecterEmployeAgence(Long idEmploye, Long idAgence);

    void desaffecterEmployeAgence(Long idEmploye);

    // Vehicule *--* Equipement  (owner = Vehicule.equipements)
    void affecterEquipementVehicule(Long idEquipement, Long idVehicule);

    void desaffecterEquipementVehicule(Long idEquipement, Long idVehicule);

    // Contrat 1--1 Reservation  (owner = Contrat.reservation)
    void affecterContratReservation(Long idContrat, Long idReservation);
}

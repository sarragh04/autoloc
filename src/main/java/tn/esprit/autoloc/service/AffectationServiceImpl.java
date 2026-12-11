package tn.esprit.autoloc.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.repository.IEmployeRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;

@Slf4j
@Service
@Transactional
public class AffectationServiceImpl implements IAffectationService {

    @Autowired
    private IVehiculeRepository vehiculeRepository;
    @Autowired
    private IAgenceRepository agenceRepository;
    @Autowired
    private IEmployeRepository employeRepository;
    @Autowired
    private IEquipementRepository equipementRepository;
    @Autowired
    private IContratRepository contratRepository;
    @Autowired
    private IReservationRepository reservationRepository;

    // ---- Vehicule *--1 Agence : owner = Vehicule ----
    @Override
    public void affecterVehiculeAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new NoSuchElementException("Vehicule introuvable, id=" + idVehicule));
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new NoSuchElementException("Agence introuvable, id=" + idAgence));
        vehicule.setAgence(agence);           // affectation sur le cote proprietaire
        vehiculeRepository.save(vehicule);
        log.info("Vehicule {} affecte a l'agence {}", idVehicule, idAgence);
    }

    @Override
    public void desaffecterVehiculeAgence(Long idVehicule) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new NoSuchElementException("Vehicule introuvable, id=" + idVehicule));
        vehicule.setAgence(null);             // on coupe le lien, sans supprimer l'entite
        vehiculeRepository.save(vehicule);
        log.info("Vehicule {} desaffecte de son agence", idVehicule);
    }

    // ---- Employe *--1 Agence : owner = Employe ----
    @Override
    public void affecterEmployeAgence(Long idEmploye, Long idAgence) {
        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() -> new NoSuchElementException("Employe introuvable, id=" + idEmploye));
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new NoSuchElementException("Agence introuvable, id=" + idAgence));
        employe.setAgence(agence);
        employeRepository.save(employe);
        log.info("Employe {} affecte a l'agence {}", idEmploye, idAgence);
    }

    @Override
    public void desaffecterEmployeAgence(Long idEmploye) {
        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() -> new NoSuchElementException("Employe introuvable, id=" + idEmploye));
        employe.setAgence(null);
        employeRepository.save(employe);
        log.info("Employe {} desaffecte de son agence", idEmploye);
    }

    // ---- Vehicule *--* Equipement : owner = Vehicule ----
    @Override
    public void affecterEquipementVehicule(Long idEquipement, Long idVehicule) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new NoSuchElementException("Vehicule introuvable, id=" + idVehicule));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new NoSuchElementException("Equipement introuvable, id=" + idEquipement));
        Set<Equipement> equipements = vehicule.getEquipements();
        if (equipements == null) {
            equipements = new HashSet<>();
        }
        equipements.add(equipement);          // add() sur le cote proprietaire
        vehicule.setEquipements(equipements);
        vehiculeRepository.save(vehicule);
        log.info("Equipement {} affecte au vehicule {}", idEquipement, idVehicule);
    }

    @Override
    public void desaffecterEquipementVehicule(Long idEquipement, Long idVehicule) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new NoSuchElementException("Vehicule introuvable, id=" + idVehicule));
        if (vehicule.getEquipements() != null) {
            vehicule.getEquipements().removeIf(e -> e.getIdEquipement().equals(idEquipement));
            vehiculeRepository.save(vehicule);
        }
        log.info("Equipement {} desaffecte du vehicule {}", idEquipement, idVehicule);
    }

    // ---- Contrat 1--1 Reservation : owner = Contrat ----
    @Override
    public void affecterContratReservation(Long idContrat, Long idReservation) {
        Contrat contrat = contratRepository.findById(idContrat)
                .orElseThrow(() -> new NoSuchElementException("Contrat introuvable, id=" + idContrat));
        Reservation reservation = reservationRepository.findById(idReservation)
                .orElseThrow(() -> new NoSuchElementException("Reservation introuvable, id=" + idReservation));
        contrat.setReservation(reservation);
        contratRepository.save(contrat);
        log.info("Contrat {} affecte a la reservation {}", idContrat, idReservation);
    }
}

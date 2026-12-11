package tn.esprit.autoloc.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
public class KeywordServiceImpl implements IKeywordService {

    @Autowired
    private IVehiculeRepository vehiculeRepository;
    @Autowired
    private IReservationRepository reservationRepository;

    @Override
    public List<Vehicule> vehiculesParStatut(StatutVehicule statut) {
        return vehiculeRepository.findByStatut(statut);
    }

    @Override
    public List<Vehicule> vehiculesParCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> rechercherVehiculesParMarque(String marque) {
        return vehiculeRepository.findByMarqueContainingIgnoreCase(marque);
    }

    @Override
    public List<Vehicule> vehiculesMoinsChersQue(BigDecimal max) {
        return vehiculeRepository.findByTarifJournalierLessThan(max);
    }

    @Override
    public long nombreVehiculesParStatut(StatutVehicule statut) {
        return vehiculeRepository.countByStatut(statut);
    }

    @Override
    public List<Reservation> reservationsParClient(Long idClient) {
        return reservationRepository.findByClientIdClient(idClient);
    }

    @Override
    public List<Reservation> reservationsParEmailClient(String email) {
        return reservationRepository.findByClientEmail(email);
    }
}

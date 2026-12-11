package tn.esprit.autoloc.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.service.tarification.TarificationService;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

@Slf4j
@Service
public class VehiculeServiceImpl implements IVehiculeService {

    @Autowired
    private IVehiculeRepository vehiculeRepository;
    @Autowired
    private VehiculeValidator vehiculeValidator;
    @Autowired
    private TarificationService tarificationService;
    @Autowired
    private JournalisationService journalisation;

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        vehiculeValidator.valider(vehicule);
        Vehicule saved = vehiculeRepository.save(vehicule);
        journalisation.creation("Vehicule", saved.getIdVehicule());
        return saved;
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        vehiculeValidator.valider(vehicule);
        Vehicule saved = vehiculeRepository.save(vehicule);
        journalisation.miseAJour("Vehicule", saved.getIdVehicule());
        return saved;
    }

    @Override
    public Vehicule retrieveVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Vehicule introuvable, id=" + id));
    }

    @Override
    public List<Vehicule> retrieveAllVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public void removeVehicule(Long id) {
        vehiculeRepository.deleteById(id);
        journalisation.suppression("Vehicule", id);
    }

    @Override
    public List<Vehicule> retrieveVehiculesDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    @Override
    public BigDecimal calculerCoutLocation(Long idVehicule, long nombreJours, String typeTarification) {
        Vehicule vehicule = retrieveVehicule(idVehicule);
        return tarificationService.calculer(typeTarification, vehicule, nombreJours);
    }
}

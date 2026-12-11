package tn.esprit.autoloc.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.util.List;

@Service
public class JpqlServiceImpl implements IJpqlService {

    @Autowired
    private IVehiculeRepository vehiculeRepository;
    @Autowired
    private IReservationRepository reservationRepository;

    @Override
    public List<Vehicule> vehiculesParAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }

    @Override
    public List<Object[]> nombreVehiculesParAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }

    @Override
    public List<Reservation> reservationsParClient(Long idClient) {
        return reservationRepository.getReservationsByClient(idClient);
    }

    @Override
    public List<Object[]> nombreReservationsParClient() {
        return reservationRepository.countReservationsByClient();
    }
}

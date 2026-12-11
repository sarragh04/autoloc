package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    // --- Keywords (chapitre 8) ---
    List<Reservation> findByStatut(StatutReservation statut);

    List<Reservation> findByClientIdClient(Long idClient);

    List<Reservation> findByClientEmail(String email);

    List<Reservation> findByVehiculeIdVehicule(Long idVehicule);

    List<Reservation> findByDateDebutBetween(LocalDate from, LocalDate to);

    List<Reservation> findByClientIdClientAndStatut(Long idClient, StatutReservation statut);

    // --- JPQL (atelier JPQL / chapitre 12) ---

    // Afficher les reservations effectuees par un client.
    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    // Compter le nombre de reservations effectuees par chaque client : [idClient, nombre].
    @Query("SELECT r.client.idClient, COUNT(r) FROM Reservation r GROUP BY r.client.idClient")
    List<Object[]> countReservationsByClient();
}

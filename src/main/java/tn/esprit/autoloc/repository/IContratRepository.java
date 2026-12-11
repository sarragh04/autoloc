package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Contrat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface IContratRepository extends JpaRepository<Contrat, Long> {

    List<Contrat> findByValide(boolean valide);

    List<Contrat> findByMontantTotalGreaterThan(BigDecimal montant);

    List<Contrat> findByDateSignatureBetween(LocalDate from, LocalDate to);

    Contrat findByReservationIdReservation(Long idReservation);
}

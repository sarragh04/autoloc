package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Client;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IClientRepository extends JpaRepository<Client, Long> {

    Client findByEmail(String email);

    Client findByNumPermis(String numPermis);

    List<Client> findByNomContainingIgnoreCase(String nom);

    List<Client> findByDateInscriptionAfter(LocalDate date);
}

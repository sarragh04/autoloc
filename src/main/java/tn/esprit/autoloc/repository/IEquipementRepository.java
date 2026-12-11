package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Equipement;

import java.util.List;

@Repository
public interface IEquipementRepository extends JpaRepository<Equipement, Long> {

    Equipement findByLibelle(String libelle);

    List<Equipement> findByLibelleContainingIgnoreCase(String libelle);
}

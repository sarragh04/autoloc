package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

@Repository
public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    // CRUD (save, findAll, findById, deleteById, count...) fourni par JpaRepository.

    // --- Keywords ---
    List<Agence> findByVille(String ville);

    List<Agence> findByNomContainingIgnoreCase(String nom);
}

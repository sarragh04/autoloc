package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // --- Keywords (chapitre 8) ---
    List<Vehicule> findByStatut(StatutVehicule statut);

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    Vehicule findByImmatriculation(String immatriculation);

    List<Vehicule> findByMarqueContainingIgnoreCase(String marque);

    List<Vehicule> findByTarifJournalierLessThan(BigDecimal max);

    List<Vehicule> findByTarifJournalierBetween(BigDecimal min, BigDecimal max);

    List<Vehicule> findByStatutAndCategorie(StatutVehicule statut, CategorieVehicule categorie);

    List<Vehicule> findByAgenceIdAgence(Long idAgence);

    long countByStatut(StatutVehicule statut);

    // --- JPQL (atelier JPQL / chapitre 12) ---

    // Afficher les vehicules appartenant a une agence donnee.
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    // Compter le nombre de vehicules de chaque agence : [idAgence, nombre].
    @Query("SELECT v.agence.idAgence, COUNT(v) FROM Vehicule v GROUP BY v.agence.idAgence")
    List<Object[]> countVehiculesByAgence();
}

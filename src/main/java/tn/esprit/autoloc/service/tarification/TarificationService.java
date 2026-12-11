package tn.esprit.autoloc.service.tarification;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Point d'entree du patron STRATEGY.
 * Spring injecte automatiquement TOUTES les strategies dans la Map,
 * la cle etant le nom du bean ("STANDARD", "WEEKEND", "LONGUE_DUREE",
 * "ENTREPRISE"). On choisit la strategie a l'execution, sans aucun if/switch
 * a maintenir -> principe Ouvert/Ferme.
 */
@Service
public class TarificationService {

    private final Map<String, StrategieTarification> strategies;

    public TarificationService(Map<String, StrategieTarification> strategies) {
        this.strategies = strategies;
    }

    public BigDecimal calculer(String typeTarification, Vehicule vehicule, long nombreJours) {
        StrategieTarification strategie = strategies.get(typeTarification);
        if (strategie == null) {
            throw new IllegalArgumentException(
                    "Strategie de tarification inconnue : " + typeTarification
                    + ". Valeurs possibles : " + strategies.keySet());
        }
        return strategie.calculerTarif(vehicule, nombreJours);
    }
}

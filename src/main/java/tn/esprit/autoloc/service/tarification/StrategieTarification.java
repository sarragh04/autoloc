package tn.esprit.autoloc.service.tarification;

import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;

/**
 * Patron de conception STRATEGY (GoF).
 * Chaque maniere de calculer le tarif d'une location est une strategie
 * interchangeable. Cela respecte le principe Ouvert/Ferme (SOLID) : on peut
 * ajouter une nouvelle tarification sans modifier le code existant.
 */
public interface StrategieTarification {

    BigDecimal calculerTarif(Vehicule vehicule, long nombreJours);
}

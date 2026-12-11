package tn.esprit.autoloc.service.tarification;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;

/** Tarif longue duree = remise de 15% a partir de 7 jours de location. */
@Component("LONGUE_DUREE")
public class TarificationLongueDuree implements StrategieTarification {

    private static final BigDecimal REMISE = new BigDecimal("0.85"); // -15%
    private static final long SEUIL_JOURS = 7;

    @Override
    public BigDecimal calculerTarif(Vehicule vehicule, long nombreJours) {
        BigDecimal base = vehicule.getTarifJournalier().multiply(BigDecimal.valueOf(nombreJours));
        if (nombreJours >= SEUIL_JOURS) {
            return base.multiply(REMISE);
        }
        return base;
    }
}

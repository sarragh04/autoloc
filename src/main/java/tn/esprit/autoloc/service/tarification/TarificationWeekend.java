package tn.esprit.autoloc.service.tarification;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;

/** Tarif week-end = tarif standard + majoration de 20%. */
@Component("WEEKEND")
public class TarificationWeekend implements StrategieTarification {

    private static final BigDecimal MAJORATION = new BigDecimal("1.20");

    @Override
    public BigDecimal calculerTarif(Vehicule vehicule, long nombreJours) {
        BigDecimal base = vehicule.getTarifJournalier().multiply(BigDecimal.valueOf(nombreJours));
        return base.multiply(MAJORATION);
    }
}

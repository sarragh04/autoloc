package tn.esprit.autoloc.service.tarification;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;

/** Tarif standard = tarif journalier x nombre de jours. */
@Component("STANDARD")
public class TarificationStandard implements StrategieTarification {

    @Override
    public BigDecimal calculerTarif(Vehicule vehicule, long nombreJours) {
        return vehicule.getTarifJournalier().multiply(BigDecimal.valueOf(nombreJours));
    }
}

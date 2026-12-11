package tn.esprit.autoloc.service.tarification;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;

/** Tarif entreprise = remise negociee de 25%. */
@Component("ENTREPRISE")
public class TarificationEntreprise implements StrategieTarification {

    private static final BigDecimal REMISE = new BigDecimal("0.75"); // -25%

    @Override
    public BigDecimal calculerTarif(Vehicule vehicule, long nombreJours) {
        BigDecimal base = vehicule.getTarifJournalier().multiply(BigDecimal.valueOf(nombreJours));
        return base.multiply(REMISE);
    }
}

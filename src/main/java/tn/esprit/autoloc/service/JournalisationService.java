package tn.esprit.autoloc.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Service de journalisation (logging) base sur l'annotation Lombok @Slf4j.
 * Centralise les messages de log metier (creation, mise a jour, suppression).
 */
@Slf4j
@Service
public class JournalisationService {

    public void info(String message) {
        log.info(message);
    }

    public void creation(String entite, Object id) {
        log.info("Creation {} (id={})", entite, id);
    }

    public void miseAJour(String entite, Object id) {
        log.info("Mise a jour {} (id={})", entite, id);
    }

    public void suppression(String entite, Object id) {
        log.warn("Suppression {} (id={})", entite, id);
    }
}

package tn.esprit.autoloc.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.RoleEmploye;
import tn.esprit.autoloc.repository.IEmployeRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Slf4j
@Service
public class EmployeServiceImpl implements IEmployeService {

    @Autowired
    private IEmployeRepository employeRepository;
    @Autowired
    private JournalisationService journalisation;

    @Override
    public Employe addEmploye(Employe employe) {
        Employe saved = employeRepository.save(employe);
        journalisation.creation("Employe", saved.getIdEmploye());
        return saved;
    }

    @Override
    public Employe updateEmploye(Employe employe) {
        Employe saved = employeRepository.save(employe);
        journalisation.miseAJour("Employe", saved.getIdEmploye());
        return saved;
    }

    @Override
    public Employe retrieveEmploye(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Employe introuvable, id=" + id));
    }

    @Override
    public List<Employe> retrieveAllEmployes() {
        return employeRepository.findAll();
    }

    @Override
    public void removeEmploye(Long id) {
        employeRepository.deleteById(id);
        journalisation.suppression("Employe", id);
    }

    @Override
    public List<Employe> retrieveEmployesParRole(RoleEmploye role) {
        return employeRepository.findByRole(role);
    }
}

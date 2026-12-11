package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.RoleEmploye;

import java.util.List;

public interface IEmployeService {

    Employe addEmploye(Employe employe);

    Employe updateEmploye(Employe employe);

    Employe retrieveEmploye(Long id);

    List<Employe> retrieveAllEmployes();

    void removeEmploye(Long id);

    List<Employe> retrieveEmployesParRole(RoleEmploye role);
}

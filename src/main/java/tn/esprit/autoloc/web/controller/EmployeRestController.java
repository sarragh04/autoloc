package tn.esprit.autoloc.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.RoleEmploye;
import tn.esprit.autoloc.service.IEmployeService;

import java.util.List;

@RestController
@RequestMapping("/api/employes")
public class EmployeRestController {

    @Autowired
    private IEmployeService employeService;

    @PostMapping
    public Employe add(@RequestBody Employe employe) {
        return employeService.addEmploye(employe);
    }

    @PutMapping
    public Employe update(@RequestBody Employe employe) {
        return employeService.updateEmploye(employe);
    }

    @GetMapping("/{id}")
    public Employe get(@PathVariable Long id) {
        return employeService.retrieveEmploye(id);
    }

    @GetMapping
    public List<Employe> getAll() {
        return employeService.retrieveAllEmployes();
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        employeService.removeEmploye(id);
    }

    @GetMapping("/role/{role}")
    public List<Employe> parRole(@PathVariable RoleEmploye role) {
        return employeService.retrieveEmployesParRole(role);
    }
}

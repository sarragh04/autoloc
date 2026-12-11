package tn.esprit.autoloc.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repository.IClientRepository;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/clients")
public class ClientRestController {

    @Autowired
    private IClientRepository clientRepository;

    @PostMapping
    public Client add(@RequestBody Client client) {
        return clientRepository.save(client);
    }

    @PutMapping
    public Client update(@RequestBody Client client) {
        return clientRepository.save(client);
    }

    @GetMapping("/{id}")
    public Client get(@PathVariable Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Client introuvable, id=" + id));
    }

    @GetMapping
    public List<Client> getAll() {
        return clientRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        clientRepository.deleteById(id);
    }
}

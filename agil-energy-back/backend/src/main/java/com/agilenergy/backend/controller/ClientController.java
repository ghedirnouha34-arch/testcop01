package com.agilenergy.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.agilenergy.backend.entity.Client;
import com.agilenergy.backend.repository.ClientRepository;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin("*")
public class ClientController {

    @Autowired
    private ClientRepository repo;

    // GET ALL
    @GetMapping
    public List<Client> getAllClients() {
        return repo.findAll();
    }

    // ADD CLIENT
    @PostMapping
    public Client addClient(@RequestBody Client client) {
        return repo.save(client);
    }

    // DELETE CLIENT
    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
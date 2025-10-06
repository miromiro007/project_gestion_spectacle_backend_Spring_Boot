package com.example.spectacle_backend.service;

import com.example.spectacle_backend.model.Client;
import com.example.spectacle_backend.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {
    @Autowired
    private ClientRepository clientRepository;

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public Optional<Client> getClientById(Long id) {
        return clientRepository.findById(id);
    }

    public Optional<Client> getClientByEmail(String email) {
        return clientRepository.findByEmail(email);
    }

    public List<Client> searchClientsByNom(String nom) {
        return clientRepository.findByNomContaining(nom);
    }

    public Client registerClient(Client client) {
        if (clientRepository.existsByEmailOrTelephone(client.getEmail(), client.getTelephone())) {
            throw new RuntimeException("Un client avec cet email ou téléphone existe déjà.");
        }
        return clientRepository.save(client);
    }

    public Client loginClient(String email, String motDePasse) {
        return clientRepository.findByEmailAndMotDePasse(email, motDePasse)
                .orElseThrow(() -> new RuntimeException("Email ou mot de passe incorrect."));
    }

    public Client updateClient(Long id, Client updatedClient) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client non trouvé."));
        client.setNom(updatedClient.getNom());
        client.setPrenom(updatedClient.getPrenom());
        client.setEmail(updatedClient.getEmail());
        client.setTelephone(updatedClient.getTelephone());
        client.setMotDePasse(updatedClient.getMotDePasse());
        return clientRepository.save(client);
    }

    public void deleteClient(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new RuntimeException("Client non trouvé.");
        }
        clientRepository.deleteById(id);
    }
}
package tn.esprit.twin.projetsc2.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.twin.projetsc2.entities.Client;
import tn.esprit.twin.projetsc2.repository.ClientRepo;
import java.util.List;

@Service
public class ClientService implements ClientInterface {
    
    @Autowired
    private ClientRepo clientRepo;

    @Override
    public List<Client> getAllClients() {
        return clientRepo.findAll();
    }

    @Override
    public Client getClientById(Long id) {
        return clientRepo.findById(id).orElse(null);
    }

    @Override
    public Client addClient(Client client) {
        return clientRepo.save(client);
    }

    @Override
    public Client updateClient(Client client) {
        return clientRepo.save(client);
    }

    @Override
    public void deleteClient(Long id) {
        clientRepo.deleteById(id);
    }

    @Override
    public List<Client> findByNom(String nom) {
        return clientRepo.findByNom(nom);
    }

    @Override
    public Client findByEmail(String email) {
        return clientRepo.findByEmail(email);
    }
}

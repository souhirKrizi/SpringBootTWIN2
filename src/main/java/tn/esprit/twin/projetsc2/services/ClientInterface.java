package tn.esprit.twin.projetsc2.services;

import tn.esprit.twin.projetsc2.entities.Client;
import java.util.List;

public interface ClientInterface {
    List<Client> getAllClients();
    Client getClientById(Long id);
    Client addClient(Client client);
    Client updateClient(Client client);
    void deleteClient(Long id);
    
    // JPQL et Keywords methods
    List<Client> findByNom(String nom);
    Client findByEmail(String email);
}

package tn.esprit.twin.projetsc2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.twin.projetsc2.entities.Client;
import java.util.List;

@Repository
public interface ClientRepo extends JpaRepository<Client, Long> {
    
    // Keyword method
    List<Client> findByNom(String nom);
    
    // JPQL query
    @Query("SELECT c FROM Client c WHERE c.email = ?1")
    Client findByEmail(String email);
}

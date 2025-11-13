package tn.esprit.twin.projetsc2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.twin.projetsc2.entities.Menu;
import tn.esprit.twin.projetsc2.entities.TypeMenu;
import java.util.List;

@Repository
public interface MenuRepo extends JpaRepository<Menu, Long> {
    
    // Keyword method
    List<Menu> findByTypeMenu(TypeMenu typeMenu);
    
    // JPQL query
    @Query("SELECT m FROM Menu m WHERE m.prixTotal BETWEEN ?1 AND ?2")
    List<Menu> findByPrixBetween(Double minPrix, Double maxPrix);
}

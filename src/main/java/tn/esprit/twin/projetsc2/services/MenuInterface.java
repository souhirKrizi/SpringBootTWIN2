package tn.esprit.twin.projetsc2.services;

import tn.esprit.twin.projetsc2.entities.Menu;
import tn.esprit.twin.projetsc2.entities.TypeMenu;
import java.util.List;

public interface MenuInterface {
    List<Menu> getAllMenus();
    Menu getMenuById(Long id);
    Menu addMenu(Menu menu);
    Menu updateMenu(Menu menu);
    void deleteMenu(Long id);
    
    // JPQL et Keywords methods
    List<Menu> findByTypeMenu(TypeMenu type);
    List<Menu> findByPrixBetween(Double minPrix, Double maxPrix);
}

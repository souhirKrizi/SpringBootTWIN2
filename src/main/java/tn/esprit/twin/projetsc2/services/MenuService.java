package tn.esprit.twin.projetsc2.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.twin.projetsc2.entities.Menu;
import tn.esprit.twin.projetsc2.entities.TypeMenu;
import tn.esprit.twin.projetsc2.repository.MenuRepo;
import java.util.List;

@Service
public class MenuService implements MenuInterface {
    
    @Autowired
    private MenuRepo menuRepo;

    @Override
    public List<Menu> getAllMenus() {
        return menuRepo.findAll();
    }

    @Override
    public Menu getMenuById(Long id) {
        return menuRepo.findById(id).orElse(null);
    }

    @Override
    public Menu addMenu(Menu menu) {
        return menuRepo.save(menu);
    }

    @Override
    public Menu updateMenu(Menu menu) {
        return menuRepo.save(menu);
    }

    @Override
    public void deleteMenu(Long id) {
        menuRepo.deleteById(id);
    }

    @Override
    public List<Menu> findByTypeMenu(TypeMenu type) {
        return menuRepo.findByTypeMenu(type);
    }

    @Override
    public List<Menu> findByPrixBetween(Double minPrix, Double maxPrix) {
        return menuRepo.findByPrixBetween(minPrix, maxPrix);
    }
}

package tn.esprit.twin.projetsc2.controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.twin.projetsc2.entities.Menu;
import tn.esprit.twin.projetsc2.entities.TypeMenu;
import tn.esprit.twin.projetsc2.services.MenuInterface;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/menus")
public class MenuController {
    
    private MenuInterface menuService;

    @PostMapping
    public ResponseEntity<Menu> createMenu(@RequestBody Menu menu) {
        Menu savedMenu = menuService.addMenu(menu);
        return new ResponseEntity<>(savedMenu, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Menu>> getAllMenus() {
        List<Menu> menus = menuService.getAllMenus();
        return ResponseEntity.ok(menus);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Menu> getMenuById(@PathVariable Long id) {
        Menu menu = menuService.getMenuById(id);
        return menu != null ? ResponseEntity.ok(menu) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Menu> updateMenu(@PathVariable Long id, @RequestBody Menu menu) {
        menu.setIdMenu(id);
        Menu updatedMenu = menuService.updateMenu(menu);
        return ResponseEntity.ok(updatedMenu);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenu(@PathVariable Long id) {
        menuService.deleteMenu(id);
        return ResponseEntity.noContent().build();
    }

    // Services JPQL et Keywords
    @GetMapping("/search/type/{type}")
    public ResponseEntity<List<Menu>> findByTypeMenu(@PathVariable TypeMenu type) {
        List<Menu> menus = menuService.findByTypeMenu(type);
        return ResponseEntity.ok(menus);
    }

    @GetMapping("/search/price-range")
    public ResponseEntity<List<Menu>> findByPrixBetween(
            @RequestParam Double minPrix,
            @RequestParam Double maxPrix) {
        List<Menu> menus = menuService.findByPrixBetween(minPrix, maxPrix);
        return ResponseEntity.ok(menus);
    }
}

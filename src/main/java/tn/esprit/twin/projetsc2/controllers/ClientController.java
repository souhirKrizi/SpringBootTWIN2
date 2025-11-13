package tn.esprit.twin.projetsc2.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.twin.projetsc2.entities.Client;
import tn.esprit.twin.projetsc2.services.ClientInterface;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/clients")
@Tag(name = "Client Management", description = "API endpoints pour la gestion des clients")
public class ClientController {
    
    private ClientInterface clientService;

    @Operation(summary = "Créer un nouveau client", description = "Crée un nouveau client avec les informations fournies")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Client créé avec succès",
                content = @Content(schema = @Schema(implementation = Client.class))),
        @ApiResponse(responseCode = "400", description = "Données du client invalides")
    })
    @PostMapping
    public ResponseEntity<Client> createClient(@RequestBody Client client) {
        Client savedClient = clientService.addClient(client);
        return new ResponseEntity<>(savedClient, HttpStatus.CREATED);
    }

    @Operation(summary = "Obtenir tous les clients", description = "Récupère la liste de tous les clients")
    @ApiResponse(responseCode = "200", description = "Liste des clients récupérée avec succès",
            content = @Content(schema = @Schema(implementation = Client.class)))
    @GetMapping
    public ResponseEntity<List<Client>> getAllClients() {
        List<Client> clients = clientService.getAllClients();
        return ResponseEntity.ok(clients);
    }

    @Operation(summary = "Obtenir un client par ID", description = "Récupère un client en utilisant son ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Client trouvé",
                content = @Content(schema = @Schema(implementation = Client.class))),
        @ApiResponse(responseCode = "404", description = "Client non trouvé")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Client> getClientById(@PathVariable Long id) {
        Client client = clientService.getClientById(id);
        return client != null ? ResponseEntity.ok(client) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Mettre à jour un client", description = "Met à jour les informations d'un client existant")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Client mis à jour avec succès",
                content = @Content(schema = @Schema(implementation = Client.class))),
        @ApiResponse(responseCode = "404", description = "Client non trouvé")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Client> updateClient(@PathVariable Long id, @RequestBody Client client) {
        client.setIdClient(id);
        Client updatedClient = clientService.updateClient(client);
        return ResponseEntity.ok(updatedClient);
    }

    @Operation(summary = "Supprimer un client", description = "Supprime un client en utilisant son ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Client supprimé avec succès"),
        @ApiResponse(responseCode = "404", description = "Client non trouvé")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id);
        return ResponseEntity.noContent().build();
    }

    // Services JPQL et Keywords
    @GetMapping("/search/nom/{nom}")
    public ResponseEntity<List<Client>> findByNom(@PathVariable String nom) {
        List<Client> clients = clientService.findByNom(nom);
        return ResponseEntity.ok(clients);
    }

    @GetMapping("/search/email/{email}")
    public ResponseEntity<Client> findByEmail(@PathVariable String email) {
        Client client = clientService.findByEmail(email);
        return client != null ? ResponseEntity.ok(client) : ResponseEntity.notFound().build();
    }
}

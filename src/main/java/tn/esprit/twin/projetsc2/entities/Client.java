package tn.esprit.twin.projetsc2.entities;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "Client")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idClient")
    private Long idClient;
    private String nom;
    private String prenom;
    private String email;
    private String identifiant;
    @Temporal(TemporalType.DATE)
    private Date datePremiereVisite;

    // Getters
    public Long getIdClient() {
        return idClient;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public Date getDatePremiereVisite() {
        return datePremiereVisite;
    }

    // Setters
    public void setIdClient(Long idClient) {
        this.idClient = idClient;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }

    public void setDatePremiereVisite(Date datePremiereVisite) {
        this.datePremiereVisite = datePremiereVisite;
    }

    public Integer getDifference() {
        return difference;
    }

    public void setDifference(Integer difference) {
        this.difference = difference;
    }

    public List<Commande> getCommandes() {
        return commandes;
    }

    public void setCommandes(List<Commande> commandes) {
        this.commandes = commandes;
    }

@Transient // ma3neha l'attribut hedha ma t7ottouch fyl BD
    Integer difference;

    @OneToMany(mappedBy = "client" ,fetch = FetchType.LAZY) // mappedBy bech t3ayet lel attribut client fil classe Commande , cascade = CascadeType.ALL : bech ki nfas5ou client yfasa5 zeda les commandes mte3ou , Les annonces ne sont chargées qu’à la demande (lazy loading).
    private List<Commande> commandes;
}

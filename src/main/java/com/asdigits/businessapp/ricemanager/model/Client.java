package com.asdigits.businessapp.ricemanager.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})

public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String nom;
    private String email;
    private String telephone;
    private String adresse;


    @ManyToOne
    @JoinColumn(name = "commercial_id")
    private Utilisateur commercialAttribue;

    @Column(name = "montant_total_achats")
    private Double montantTotalAchats;

    @Column(name = "date_derniere_achat")
    private LocalDate dateDernierAchat;

    @Column(name = "date_creation")
    private LocalDate dateCreation;

    @Enumerated(EnumType.STRING)
    private Statut statut;

    @JsonIgnore
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<Vente> ventes;

    public enum Statut {
        ACTIF, INACTIF
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public Utilisateur getCommercialAttribue() {
        return commercialAttribue;
    }

    public void setCommercialAttribue(Utilisateur commercialAttribue) {
        this.commercialAttribue = commercialAttribue;
    }

    public Double getMontantTotalAchats() {
        return montantTotalAchats;
    }

    public void setMontantTotalAchats(Double montantTotalAchats) {
        this.montantTotalAchats = montantTotalAchats;
    }

    public LocalDate getDateDernierAchat() {
        return dateDernierAchat;
    }

    public void setDateDernierAchat(LocalDate dateDernierAchat) {
        this.dateDernierAchat = dateDernierAchat;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
        this.statut = statut;
    }

    public List<Vente> getVentes() {
        return ventes;
    }

    public void setVentes(List<Vente> ventes) {
        this.ventes = ventes;
    }
}


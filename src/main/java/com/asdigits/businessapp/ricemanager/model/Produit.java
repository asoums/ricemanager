package com.asdigits.businessapp.ricemanager.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    private String description;

    @NotNull(message="Le prix est obligatoire")
    private double prixParKg;

    @NotNull(message = "Le nombre de jours de relance est obligatoire")
    private int joursRelance;

    @NotNull(message = "Le type de riz est obligatoire")
    private String typeRiz;

    @NotNull(message = "Le poids est obligatoire")
    double poids;

    @NotNull(message = "Le statut est obligatoire")
    @Enumerated(EnumType.STRING)
    private Statut statut;

    private LocalDate dateCreation = LocalDate.now();


    @OneToMany(mappedBy = "produit", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VenteProduit> lignes = new ArrayList<>();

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

    public String getTypeRiz() {
        return typeRiz;
    }

    public void setTypeRiz(String typeRiz) {
        this.typeRiz = typeRiz;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPoids() {
        return poids;
    }

    public void setPoids(double poids) {
        this.poids = poids;
    }

    public double getPrixParKg() {
        return prixParKg;
    }

    public void setPrixParKg(double prixParKg) {
        this.prixParKg = prixParKg;
    }

    public int getJoursRelance() {
        return joursRelance;
    }

    public void setJoursRelance(int joursRelance) {
        this.joursRelance = joursRelance;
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





}



package com.asdigits.businessapp.ricemanager.model;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "application_config")
public class ApplicationConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // Nombre de jours avant relance
    @Column(nullable = false)
    private int joursAvantRelance;

    @Column(nullable = false, unique = true)
    private String cle;  // ex: "relance.jours"

    @Column(columnDefinition = "TEXT")
    private String description;

    // Getters / setters

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public int getJoursAvantRelance() {
        return joursAvantRelance;
    }

    public String emailsDiffussion;

    public String getEmailsDiffussion() {
        return emailsDiffussion;
    }

    public void setEmailsDiffussion(String emailsDiffussion) {
        this.emailsDiffussion = emailsDiffussion;
    }

    public void setJoursAvantRelance(int joursAvantRelance) {
        this.joursAvantRelance = joursAvantRelance;
    }

    public String getCle() {
        return cle;
    }

    public void setCle(String cle) {
        this.cle = cle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}


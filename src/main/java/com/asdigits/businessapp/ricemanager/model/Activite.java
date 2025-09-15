package com.asdigits.businessapp.ricemanager.model;


import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class Activite{

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String description;
    private String time; // exemple : "il y a 2 heures"
    private String iconClass; // ex : "bi bi-cart"
    private String color; // ex : "bg-primary text-white"

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "utilisateur_id")
    Utilisateur utilisateur;

    public Activite() {

    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public Activite(String description, String time, String iconClass, String color) {
            this.description = description;
            this.time = time;
            this.iconClass = iconClass;
            this.color = color;
    }
    public Activite(String description, String time, String iconClass, String color,Utilisateur utilisateur) {
        this.description = description;
        this.time = time;
        this.iconClass = iconClass;
        this.color = color;
        this.utilisateur = utilisateur;
    }



    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getIconClass() {
        return iconClass;
    }

    public void setIconClass(String iconClass) {
        this.iconClass = iconClass;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}

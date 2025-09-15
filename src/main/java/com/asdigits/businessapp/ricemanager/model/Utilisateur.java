package com.asdigits.businessapp.ricemanager.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
public class Utilisateur implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true)
    private String username;

    private String nom;
    private String email;
    @Enumerated(EnumType.STRING)
    private Role role;
    private String telephone;
    private boolean actif;

    private String password;

    @Column(name = "date_creation")
    private LocalDate dateCreation=LocalDate.now();


    @JsonIgnore
    @OneToMany(mappedBy = "commercial")
    private List<Vente> ventesRealisees;

    @JsonIgnore
    @OneToMany(mappedBy = "attribueA")
    private List<Relance> relancesAttribuees;

    @JsonIgnore
    @OneToMany(mappedBy = "termineePar")
    private List<Relance> relancesTerminees;

    @JsonIgnore
    @OneToMany(mappedBy = "commercialAttribue")
    private List<Client> clients;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + getRole().name()));
    }


    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }

    public enum Role {
        ADMIN, COMMERCIAL,SUPERADMIN,GESTIONNAIRE
    }

    // getters / setters


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }


    public List<Vente> getVentesRealisees() {
        return ventesRealisees;
    }

    public void setVentesRealisees(List<Vente> ventesRealisees) {
        this.ventesRealisees = ventesRealisees;
    }

    public List<Relance> getRelancesAttribuees() {
        return relancesAttribuees;
    }

    public void setRelancesAttribuees(List<Relance> relancesAttribuees) {
        this.relancesAttribuees = relancesAttribuees;
    }

    public List<Relance> getRelancesTerminees() {
        return relancesTerminees;
    }

    public void setRelancesTerminees(List<Relance> relancesTerminees) {
        this.relancesTerminees = relancesTerminees;
    }

    public List<Client> getClients() {
        return clients;
    }

    public void setClients(List<Client> clients) {
        this.clients = clients;
    }
}


package com.asdigits.businessapp.ricemanager.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
public class Vente {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    String numVente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;

    String contact;

    private double montantTotal;

    @Column(name = "date_vente")
    private LocalDate dateVente;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "commercial_id")
    private Utilisateur commercial;

    @Column(name = "date_relance")
    private LocalDate dateRelance;

    @Column(name = "date_enregistrement")
    private LocalDate dateEnregistrement=LocalDate.now();

    @Column(columnDefinition = "TEXT")
    private String notes;


    @OneToOne(mappedBy = "vente", cascade = CascadeType.ALL)
    private Relance relance;



    @OneToMany(mappedBy = "vente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VenteProduit> lignes = new ArrayList<>();


    public String getNumVente() {
        return numVente;
    }

    public void setNumVente(String numVente) {
        this.numVente = numVente;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public List<VenteProduit> getLignes() {
        return lignes;
    }

    public void setLignes(List<VenteProduit> lignes) {
        this.lignes = lignes;
    }

    public LocalDate getDateEnregistrement() {
        return dateEnregistrement;
    }

    public void setDateEnregistrement(LocalDate dateEnregistrement) {
        this.dateEnregistrement = dateEnregistrement;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }


    public double getMontantTotal() {
        return montantTotal;
    }

    public void
    setMontantTotal(double montantTotal) {
        this.montantTotal = montantTotal;
    }

    public LocalDate getDateVente() {
        return dateVente;
    }

    public void setDateVente(LocalDate dateVente) {
        this.dateVente = dateVente;
    }

    public Utilisateur getCommercial() {
        return commercial;
    }

    public void setCommercial(Utilisateur commercial) {
        this.commercial = commercial;
    }

    public LocalDate getDateRelance() {
        return dateRelance;
    }

    public void setDateRelance(LocalDate dateRelance) {
        this.dateRelance = dateRelance;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Relance getRelance() {
        return relance;
    }

    public void setRelance(Relance relance) {
        this.relance = relance;
    }
}

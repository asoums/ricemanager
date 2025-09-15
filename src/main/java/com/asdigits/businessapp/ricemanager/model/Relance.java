package com.asdigits.businessapp.ricemanager.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
public class Relance {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;


    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vente_id")
    private Vente vente;

    @Enumerated(EnumType.STRING)
    private TypeRelance type;

    @Column(name = "date_programmee")
    private LocalDate dateProgrammee;

    @Enumerated(EnumType.STRING)
    private StatutRelance statut;


    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "attribue_a")
    private Utilisateur attribueA;

    private String notes;

    @Column(name = "terminee_le")
    private LocalDate termineeLe;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "terminee_par")
    private Utilisateur termineePar;

    public enum TypeRelance {
        TELEPHONE, SMS
    }

    public enum StatutRelance {
        A_RELANCER, EN_ATTENTE, TERMINEE,ENREGISTRER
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

    public Vente getVente() {
        return vente;
    }

    public void setVente(Vente vente) {
        this.vente = vente;
    }

    public TypeRelance getType() {
        return type;
    }

    public void setType(TypeRelance type) {
        this.type = type;
    }

    public LocalDate getDateProgrammee() {
        return dateProgrammee;
    }

    public void setDateProgrammee(LocalDate dateProgrammee) {
        this.dateProgrammee = dateProgrammee;
    }

    public StatutRelance getStatut() {
        return statut;
    }

    public void setStatut(StatutRelance statut) {
        this.statut = statut;
    }

    public Utilisateur getAttribueA() {
        return attribueA;
    }

    public void setAttribueA(Utilisateur attribueA) {
        this.attribueA = attribueA;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDate getTermineeLe() {
        return termineeLe;
    }

    public void setTermineeLe(LocalDate termineeLe) {
        this.termineeLe = termineeLe;
    }

    public Utilisateur getTermineePar() {
        return termineePar;
    }

    public void setTermineePar(Utilisateur termineePar) {
        this.termineePar = termineePar;
    }
}


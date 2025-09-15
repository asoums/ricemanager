package com.asdigits.businessapp.ricemanager.model;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
public class VenteRequest {
    private UUID clientId;
    private UUID commercialId;
    private LocalDate dateVente;
    private LocalDate dateRelance;
    private String notes;
    private List<Ligne> lignes;

    @Data
    public static class Ligne {
        private UUID produitId;
        private int quantite;
        private double prixUnitaire;
    }
}
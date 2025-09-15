package com.asdigits.businessapp.ricemanager.service;

import com.asdigits.businessapp.ricemanager.model.*;
import com.asdigits.businessapp.ricemanager.repo.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.time.LocalDate;
import java.time.Month;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.*;
import java.util.stream.Collectors;

import static org.springframework.util.ObjectUtils.isEmpty;

@Service
public class VenteService {

    @Autowired
    ClientRepo clientRepo;

    @Autowired
    VenteRepo venteRepo;

    @Autowired
    RelanceRepo relanceRepo;

    @Autowired
    UtilisateurRepo utilisateurRepo;

    @Autowired
    ProduitRepo produitRepo;


    @Transactional
    public Vente saveVente(Vente vente) {
        // Calcul du montant total
        /* = vente.getLignes().stream()
                .mapToDouble(ligne -> ligne.getQuantite() * ligne.getProduit().getPrixParKg())
                .sum();*/

        // Calcul de la date de relance (selon la logique définie)
        //LocalDate dateRelance = calculerDateRelance(vente);
        //vente.setDateRelance(dateRelance);

        // Création de la relance associée
        Relance relance = new Relance();
        relance.setVente(vente);
        //relance.setDateProgrammee(dateRelance);
        relance.setType(Relance.TypeRelance.TELEPHONE);
        relance.setStatut(Relance.StatutRelance.ENREGISTRER);
        relance.setClient(vente.getClient());
        relance.setAttribueA(vente.getCommercial());
        vente.setRelance(relance);

        double montantTotal=0;
        int nbreJours=0;
        for (VenteProduit ligne : vente.getLignes()) {
            ligne.setVente(vente);
            Produit produit = produitRepo.findById(ligne.getProduit().getId()).orElse(null);
            assert produit != null;
            montantTotal=montantTotal+(ligne.getQuantite()*produit.getPrixParKg());
            nbreJours+=(ligne.getQuantite()*produit.getJoursRelance());
        }
        vente.setMontantTotal(montantTotal);
        if(vente.getDateRelance()!=null && !isEmpty(vente.getDateRelance())){
            vente.setDateRelance(vente.getDateRelance());
        }else{
            vente.setDateRelance(vente.getDateVente().plusDays(nbreJours));
        }
        relance.setDateProgrammee(vente.getDateRelance());
        // Sauvegarder la vente et cascade => sauvegarde aussi les lignes + relance
        return venteRepo.save(vente);
    }


    /**
     * Logique métier pour calculer la date de relance selon la quantité achetée
     */
    private LocalDate calculerDateRelance(Vente vente) {

        int nbreJours=0;

        for (VenteProduit ligne : vente.getLignes()) {
            nbreJours+=(ligne.getQuantite()*ligne.getProduit().getJoursRelance());
        }
        return  vente.getDateVente().plusDays(nbreJours);

        /*return vente.getLignes().stream()
                .map(ligne -> {
                    Produit produit = ligne.getProduit();
                    int quantite = ligne.getQuantite();
                    return vente.getDateVente().plusDays((long) quantite * produit.getJoursRelance());
                })
                .min(LocalDate::compareTo) // on prend la date la plus proche
                .orElse(vente.getDateVente().plusDays(7)); // fallback si aucune ligne (par ex. +7 jours)*/
    }

    public Vente findById(UUID id) {
        return venteRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Vente introuvable"));
    }

    public void save(Vente vente) {
        venteRepo.save(vente);
    }

    public void deleteById(UUID id) {
        venteRepo.deleteById(id);
    }

    public List<Vente> findAll() {
        return venteRepo.findAll();
    }

    public CarteStatistique getCarteStatistique() {
        List<Vente> ventes = venteRepo.findAll();

        double variation=calculerVariationMensuelle();
        CarteStatistique carteStatistique= new  CarteStatistique("Ventes totales", String.valueOf(ventes.size()),
                "bi-bag-fill", "bg-purple text-purple", "+"+variation+"%", true);
        if (variation<0)
            carteStatistique=new CarteStatistique("Ventes totales", String.valueOf(ventes.size()),
                    "bi-bag-fill", "bg-purple text-purple", "-"+variation+"%", false);

        return carteStatistique;
    }

    public double calculerVariationMensuelle() {
        YearMonth moisActuel = YearMonth.now();
        YearMonth moisPrecedent = moisActuel.minusMonths(1);

        // bornes des dates
        LocalDate debutMoisActuel = moisActuel.atDay(1);
        LocalDate finMoisActuel = moisActuel.atEndOfMonth();
        LocalDate debutMoisPrecedent = moisPrecedent.atDay(1);
        LocalDate finMoisPrecedent = moisPrecedent.atEndOfMonth();

        // récupérer ventes par mois
        List<Vente> ventesActuelles = venteRepo.findByDateVenteBetween(debutMoisActuel, finMoisActuel);
        List<Vente> ventesPrecedentes = venteRepo.findByDateVenteBetween(debutMoisPrecedent, finMoisPrecedent);

        double totalActuel = ventesActuelles.stream()
                .mapToDouble(Vente::getMontantTotal)
                .sum();

        double totalPrecedent = ventesPrecedentes.stream()
                .mapToDouble(Vente::getMontantTotal)
                .sum();

        if (totalPrecedent == 0) {
            return totalActuel > 0 ? 100.0 : 0.0; // si aucun chiffre le mois dernier, on renvoie +100% ou 0%
        }

        return ((totalActuel - totalPrecedent) / totalPrecedent) * 100;
    }

    /*public Map<String, Long> getVentesParMois() {
        Map<String, Long> result = new LinkedHashMap<>();
        List<Object[]> rows = venteRepo.countVentesParMois();
        for (Object[] row : rows) {
            result.put((String) row[0], ((Number) row[1]).longValue());
        }
        return result;
    }

    public Map<String, Long> getVentesParMois() {
        Map<String, Long> result = new LinkedHashMap<>();
        List<Object[]> data = venteRepo.countVentesParMois();

        for (Object[] row : data) {
            Integer mois = (Integer) row[0];
            Long count = (Long) row[1];
            result.put(Month.of(mois).getDisplayName(TextStyle.FULL, Locale.FRENCH), count);
        }
        return result;
    }

    public Map<String, Long> getVentesParCommercial() {
        Map<String, Long> result = new LinkedHashMap<>();
        List<Object[]> data = venteRepo.countVentesParCommercial();

        for (Object[] row : data) {
            String commercial = (String) row[0];
            Long count = (Long) row[1];
            result.put(commercial, count);
        }
        return result;
    }

    public Map<String, Long> getVentesParProduit() {
        Map<String, Long> result = new LinkedHashMap<>();
        List<Object[]> data = venteRepo.countVentesParProduit();

        for (Object[] row : data) {
            String produit = (String) row[0];
            Long quantite = (Long) row[1];
            result.put(produit, quantite);
        }
        return result;
    }*/

    public Map<String, Long> getVentesParMois() {
        Map<String, Long> result = new LinkedHashMap<>();
        List<Object[]> data = venteRepo.countVentesParMois();

        for (Object[] row : data) {
            Integer mois = (Integer) row[0];
            Long count = (Long) row[1];
            result.put(Month.of(mois).getDisplayName(TextStyle.FULL, Locale.FRENCH), count);
        }
        return result;
    }

    public Map<String, Double> getMontantParMois() {
        Map<String, Double> result = new LinkedHashMap<>();
        List<Object[]> data = venteRepo.sumMontantParMois();

        for (Object[] row : data) {
            Integer mois = (Integer) row[0];
            Double total = (Double) row[1];
            result.put(Month.of(mois).getDisplayName(TextStyle.FULL, Locale.FRENCH), total);
        }
        return result;
    }

    public Map<String, Long> getVentesParCommercial() {
        Map<String, Long> result = new LinkedHashMap<>();
        List<Object[]> data = venteRepo.countVentesParCommercial();

        for (Object[] row : data) {
            String commercial = (String) row[0];
            Long count = (Long) row[1];
            result.put(commercial, count);
        }
        return result;
    }

    public Map<String, Long> getVentesParProduit() {
        Map<String, Long> result = new LinkedHashMap<>();
        List<Object[]> data = venteRepo.countVentesParProduit();

        for (Object[] row : data) {
            String produit = (String) row[0];
            Long quantite = (Long) row[1];
            result.put(produit, quantite);
        }
        return result;
    }

}

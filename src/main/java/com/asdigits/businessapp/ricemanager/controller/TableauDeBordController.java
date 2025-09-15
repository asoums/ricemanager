package com.asdigits.businessapp.ricemanager.controller;

import com.asdigits.businessapp.ricemanager.model.Activite;
import com.asdigits.businessapp.ricemanager.model.CarteStatistique;
import com.asdigits.businessapp.ricemanager.service.ActiviteService;
import com.asdigits.businessapp.ricemanager.service.ClientService;
import com.asdigits.businessapp.ricemanager.service.VenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class TableauDeBordController {

    @Autowired
    ActiviteService activiteService;

    @Autowired
    ClientService clientService;

    @Autowired
    VenteService venteService;

    @GetMapping("/tableau-de-bord")
    public String showDashboard(Model model) {

        List<Activite> activities = activiteService.getAllActivites();
        List<Activite> activitiesNew = activities.stream()
                .limit(5)
                .collect(Collectors.toList());

        List<CarteStatistique> statsCards = List.of(
                clientService.getCarteStatistique(),
                venteService.getCarteStatistique()
        );

        model.addAttribute("statsCards", statsCards);
        model.addAttribute("activitiesNew", activitiesNew);
        model.addAttribute("pageTitle", "MAPRODIS - Tableau de bord");
        model.addAttribute("view","dashboard");

        /*Vente du mois*/

        Map<String, Long> ventesParMois = venteService.getVentesParMois();
        model.addAttribute("moisLabels", ventesParMois.keySet());
        model.addAttribute("moisData", ventesParMois.values());

        model.addAttribute("ventesParMois", venteService.getVentesParMois());
        model.addAttribute("montantParMois", venteService.getMontantParMois());
        model.addAttribute("ventesParCommercial", venteService.getVentesParCommercial());
        model.addAttribute("ventesParProduit", venteService.getVentesParProduit());

        return "layout";
    }

    /*
    @GetMapping("/tableau-de-bord")
    public String afficherTableauDeBord(Model model) {

        List<Map<String, Object>> stats = new ArrayList<>();

        Map<String, Object> card1 = new HashMap<>();
        card1.put("title", "Ventes totales");
        card1.put("value", "1 250 000 FCFA");
        card1.put("iconClass", "bi bi-bar-chart-line");
        card1.put("colorClass", "bg-primary-subtle text-primary");
        card1.put("change", "+8%");
        card1.put("isPositive", true);

        stats.add(card1);
// ... ajouter d'autres cartes

        model.addAttribute("statsCards", stats);





        //---------------------------------------------
        List<String> months = List.of("Jan", "Fév", "Mar", "Avr", "Mai", "Juin");
        List<Integer> revenues = List.of(4000, 3000, 5000, 4500, 6000, 5500);

        model.addAttribute("months", months);
        model.addAttribute("revenues", revenues);

        // autres attributs...

        model.addAttribute("pageTitle", "Tableau de bord");

        return "dashboard";

        //-----------------------------





        List<CarteStatistique> cartes = List.of(
                new CarteStatistique("Total des ventes", "1 234", "bi bi-cart", "green", "+4,5%"),
                new CarteStatistique("Annulations", "56", "bi bi-x-circle", "orange", "-2,3%"),
                new CarteStatistique("Commandes", "879", "bi bi-box", "blue", "+1,2%")
        );

        model.addAttribute("cartesStatistiques", cartes);
        return "admin/dashboard"; // ou "dashboard.html"







        //--------------------------------------------------
        List<Map<String, Object>> activities = List.of(
                Map.of(
                        "id", 1,
                        "type", "vente",
                        "description", "Nouvelle vente enregistrée pour ABC Restaurant",
                        "time", "il y a 2 heures",
                        "iconClass", "bi bi-bag-check text-success",
                        "color", "bg-success bg-opacity-10 text-success"
                ),
                Map.of(
                        "id", 2,
                        "type", "client",
                        "description", "Nouveau client Golden Dragon Cuisine ajouté",
                        "time", "il y a 4 heures",
                        "iconClass", "bi bi-person text-primary",
                        "color", "bg-primary bg-opacity-10 text-primary"
                ),
                Map.of(
                        "id", 3,
                        "type", "rappel",
                        "description", "Rappel envoyé à Metro Deli",
                        "time", "il y a 1 jour",
                        "iconClass", "bi bi-bell text-warning",
                        "color", "bg-warning bg-opacity-10 text-warning"
                ),
                Map.of(
                        "id", 4,
                        "type", "vente",
                        "description", "Vente terminée pour City Bistro",
                        "time", "il y a 2 jours",
                        "iconClass", "bi bi-bag-check text-success",
                        "color", "bg-success bg-opacity-10 text-success"
                )
        );

        model.addAttribute("activities", activities);

        // autres données...

        model.addAttribute("pageTitle", "Tableau de bord");


    }*/

}

package com.asdigits.businessapp.ricemanager.controller;

import com.asdigits.businessapp.ricemanager.model.Activite;
import com.asdigits.businessapp.ricemanager.model.Utilisateur;
import com.asdigits.businessapp.ricemanager.service.ActiviteService;
import com.asdigits.businessapp.ricemanager.service.ApplicationConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.text.SimpleDateFormat;
import java.util.Date;


@Controller
public class ConfigController {

    @Autowired
    private ApplicationConfigService configService;

    @Autowired
    ActiviteService activiteService;

    @GetMapping("/config")
    public String showForm(Model model) {
        model.addAttribute("joursAvantRelance", configService.getJoursAvantRelance());
        model.addAttribute("emailsDiffusion", configService.getEmails());
        model.addAttribute("view", "config-relance");

        model.addAttribute("pageTitle", "MAPRODIS - Configuration");
        return "layout";
    }

    @PostMapping("/config")
    public String update(@RequestParam int jours,@RequestParam String emailsDiffusion,
                         RedirectAttributes redirectAttributes,
                         @AuthenticationPrincipal Utilisateur utilisateur) {
        configService.updateJoursAvantRelance(jours,emailsDiffusion);

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

// Création de l'activité
        Activite modificationJoursRelance = new Activite(
                "Mise à jour du nombre de jours avant relance- Nouvelle valeur : " + jours,
                timestamp,
                "bi bi-calendar-check",
                "bg-warning text-dark",
                utilisateur
        );
        activiteService.saveActivite(modificationJoursRelance);
        redirectAttributes.addFlashAttribute("toastMessage", "Mise à jour effectuée avec succès !");
        redirectAttributes.addFlashAttribute("toastType", "success");
        return "redirect:/config";
    }
}


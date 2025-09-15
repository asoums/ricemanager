package com.asdigits.businessapp.ricemanager.controller;

import com.asdigits.businessapp.ricemanager.model.Utilisateur;
import com.asdigits.businessapp.ricemanager.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CompteController {

    @Autowired
    UtilisateurService utilisateurService;

    @GetMapping("/compte")
    public String accountPage(Authentication authentication, Model model, @AuthenticationPrincipal Utilisateur utilisateur) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login"; // redirection si non connecté
        }
        model.addAttribute("utilisateur", utilisateur);
        model.addAttribute("view","account");
        model.addAttribute("pageTitle", "MAPRODIS - Mon Compte");
        return "layout";
    }

    @GetMapping("/change-password")
    public String changePasswordForm() {
        return "redirect:/compte";
    }


    @PostMapping("/change-password")
    public String changePassword(
            Authentication authentication,
            @RequestParam("oldPassword") String currentPassword,
            @RequestParam("newPassword") String newPassword,
            @RequestParam("confirmPassword") String confirmPassword,
            Model model,
            RedirectAttributes redirectAttributes,
            @AuthenticationPrincipal Utilisateur utilisateur
    ) {
        if (!new BCryptPasswordEncoder(12).matches(currentPassword, utilisateur.getPassword())) {
            redirectAttributes.addFlashAttribute("toastMessage", "L’ancien mot de passe est incorrect.");
            redirectAttributes.addFlashAttribute("toastType", "error");
            return "redirect:/compte";
        }

        if (!newPassword.equals(confirmPassword)) {
            redirectAttributes.addFlashAttribute("toastMessage", "Les nouveaux mots de passe ne correspondent pas.");
            redirectAttributes.addFlashAttribute("toastType", "error");
            return "redirect:/compte";
        }

        // Mettre à jour le mot de passe
        utilisateur.setPassword(new BCryptPasswordEncoder(12).encode(newPassword));
        utilisateurService.save(utilisateur);
        redirectAttributes.addFlashAttribute("toastMessage", "Mot de passe modifié avec succès !");
        redirectAttributes.addFlashAttribute("toastType", "success");

        return "redirect:/compte";
    }
}


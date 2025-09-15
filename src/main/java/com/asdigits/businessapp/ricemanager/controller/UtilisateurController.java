package com.asdigits.businessapp.ricemanager.controller;

import com.asdigits.businessapp.ricemanager.model.Activite;
import com.asdigits.businessapp.ricemanager.model.Relance;
import com.asdigits.businessapp.ricemanager.model.Utilisateur;
import com.asdigits.businessapp.ricemanager.service.ActiviteService;
import com.asdigits.businessapp.ricemanager.service.ClientService;
import com.asdigits.businessapp.ricemanager.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import static java.time.LocalTime.now;

@Controller
@RequestMapping("/utilisateurs")
public class UtilisateurController {
    @Autowired
    ClientService clientService;

    @Autowired
    UtilisateurService utilisateurService;

    @Autowired
    ActiviteService activiteService;


    @GetMapping
    public String getUtilisateurs(Model model){
        List<Utilisateur> utilisateurs=utilisateurService.getAllUsers();
        model.addAttribute("utilisateurs",utilisateurs.stream().filter(user-> user.getRole() != Utilisateur.Role.SUPERADMIN));

        model.addAttribute("nbCompteActif", utilisateurs.stream().filter(r -> r.isActif()).count());
        model.addAttribute("nbCompteInactif", utilisateurs.stream().filter(r -> !r.isActif()).count());
        model.addAttribute("nbAdmin", utilisateurs.stream().filter(r -> r.getRole() == Utilisateur.Role.GESTIONNAIRE).count());
        model.addAttribute("nbCommercial", utilisateurs.stream().filter(r -> r.getRole() == Utilisateur.Role.ADMIN).count());

        model.addAttribute("utilisateur",new Utilisateur());
        model.addAttribute("availableCustomers",clientService.findAll());
        model.addAttribute("pageTitle", "MAPRODIS - Utilisateurs");
        model.addAttribute("view","user");
        return "layout";
    }

    @PostMapping("/save")
    public String saveUser(@ModelAttribute("utilisateur") Utilisateur utilisateur,
                           BindingResult result, RedirectAttributes redirectAttributes,
                           @AuthenticationPrincipal Utilisateur user) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("toastMessage", "Erreur lors de l'enregistrement de l'utilisateur.");
            redirectAttributes.addFlashAttribute("toastType", "danger");
            return "redirect:/utilisateurs";
        }

        if (utilisateur.getId() != null) {
            Utilisateur existing = utilisateurService.findById(utilisateur.getId());
            existing.setNom(utilisateur.getNom());
            existing.setUsername(utilisateur.getUsername());
            existing.setTelephone(utilisateur.getTelephone());
            existing.setEmail(utilisateur.getEmail());
            existing.setRole(utilisateur.getRole());
            existing.setActif(utilisateur.isActif());
            if (!utilisateur.getPassword().isEmpty()) {
                existing.setPassword(new BCryptPasswordEncoder().encode(utilisateur.getPassword()));
            }
            utilisateurService.save(existing);
            Activite activite = new Activite(
                    "Utilisateur mis à jour: " + user.getUsername(),
                    new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                    "bi bi-pencil-square",
                    "bg-warning text-dark", user
            );
            activiteService.saveActivite(activite);
            redirectAttributes.addFlashAttribute("toastMessage", "Utilisateur mis à jour avec succès !");
        } else {
            utilisateur.setPassword(new BCryptPasswordEncoder().encode(utilisateur.getPassword()));
            utilisateurService.save(utilisateur);
            Activite activite= new Activite(
                    "Nouvel utilisateur créé: " + utilisateur.getUsername(),
                    new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                    "bi bi-person-plus",
                    "bg-primary text-white",
                    user
            );
            activiteService.saveActivite(activite);
            redirectAttributes.addFlashAttribute("toastMessage", "Utilisateur créé avec succès !");
        }

        redirectAttributes.addFlashAttribute("toastType", "success");
        return "redirect:/utilisateurs";
    }

    @GetMapping("/api/edit/{id}")
    @ResponseBody
    public ResponseEntity<Utilisateur> getUserById(@PathVariable UUID id) {
        Utilisateur user = utilisateurService.findById(id);
        return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable UUID id,RedirectAttributes redirectAttributes,
                                @AuthenticationPrincipal Utilisateur util) {
        Utilisateur user = utilisateurService.findById(id);
        utilisateurService.deleteById(id);
        Activite suppressionUser = new Activite(
                "Utilisateur supprimé : " + user.getUsername(),
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                "bi bi-person-dash",       // icône Bootstrap pour suppression utilisateur
                "bg-danger text-white",    // rouge danger
                util // ou l'utilisateur courant qui effectue l'action
        );
        redirectAttributes.addFlashAttribute("toastMessage", "Utilisateur supprimé avec succès !");
        redirectAttributes.addFlashAttribute("toastType", "success");
        return "redirect:/utilisateurs";
    }


}

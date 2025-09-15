package com.asdigits.businessapp.ricemanager.controller;


import com.asdigits.businessapp.ricemanager.model.Utilisateur;
import com.asdigits.businessapp.ricemanager.service.EmailService;
import com.asdigits.businessapp.ricemanager.service.UtilisateurService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Objects;

@Controller


public class AcceuilController {


    @Autowired
    UtilisateurService utilisateurService;

    @Autowired
    EmailService emailService;


    @GetMapping
    public String index(Model model, Authentication authentication) {
        return "redirect:/login";
    }


    @GetMapping("/login")
    public String loginPage(Model model,@RequestParam(value = "success",required = false) String success,
                            Authentication authentication,@AuthenticationPrincipal Utilisateur principal) {
        model.addAttribute("utilisateur", new Utilisateur());
        if (authentication != null && authentication.isAuthenticated()) {
            System.out.println(principal);
            return "redirect:/compte";
        }
        if (Objects.equals(success, "false")) {
            model.addAttribute("toastType", "error");
            model.addAttribute("toastMessage", "Nom d'utilisateur ou Mot de passe Incorrecte.");
        }
        model.addAttribute("pageTitle","MAPRODIS - Login");
        return "login";
    }

    @GetMapping("/creer-compte")
    public String register(Model model, Utilisateur utilisateur) {
        model.addAttribute("utilisateur", new Utilisateur());
        model.addAttribute("pageTitle","MAPRODIS - Creation de compte");
        return "register";
    }

    @PostMapping("/creer-compte")
    public String saveUserMail(@Valid @ModelAttribute Utilisateur utilisateur,
                               Model model, BindingResult result,
                               @RequestParam("confirmPassword") String confirmPassword, RedirectAttributes redirectAttributes){
        try {
            if (result.hasErrors()) {
                model.addAttribute("utilisateur", utilisateur);
                model.addAttribute("pageTitle","MAPRODIS - Creation de compte");
                return "register";
            }

            if (!confirmPassword.equals(utilisateur.getPassword())) {
                redirectAttributes.addFlashAttribute("toastType", "error");
                redirectAttributes.addFlashAttribute("toastMessage", "Non enregistré.");
                model.addAttribute("utilisateur", utilisateur);
                model.addAttribute("pageTitle","MAPRODIS - Creation de compte");
                return "register";
            }

            utilisateur.setPassword(new BCryptPasswordEncoder(12).encode(utilisateur.getPassword()));
            utilisateur.setRole(Utilisateur.Role.COMMERCIAL);
            utilisateur.setActif(false);
            utilisateurService.save(utilisateur);
            redirectAttributes.addFlashAttribute("toastType", "success");
            redirectAttributes.addFlashAttribute("toastMessage", "Enregistré avec succès.");

            return "redirect:/login";
        }catch (Exception e){
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("toastType", "error");
            redirectAttributes.addFlashAttribute("toastMessage", "Non enregistré.");
            return "redirect:/login";
        }
    }

    @GetMapping("/envoi/{email}")
    @ResponseBody
    public Boolean envoi(@PathVariable String email) {
        return emailService.sendEmail(email);
    }
}

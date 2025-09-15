package com.asdigits.businessapp.ricemanager.controller;


import com.asdigits.businessapp.ricemanager.model.Activite;
import com.asdigits.businessapp.ricemanager.model.Client;
import com.asdigits.businessapp.ricemanager.model.Utilisateur;
import com.asdigits.businessapp.ricemanager.service.ActiviteService;
import com.asdigits.businessapp.ricemanager.service.ClientService;
import com.asdigits.businessapp.ricemanager.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static java.time.LocalTime.now;

@RequestMapping("/clients")
@Controller
public class ClientController {

    @Autowired
    ClientService clientService;

    @Autowired
    UtilisateurService utilisateurService;

    @Autowired
    ActiviteService activiteService;

    @GetMapping
    public String getClients(Model model, @AuthenticationPrincipal Utilisateur utilisateur) {

        List<Client> clients = clientService.findAll();
        List<Utilisateur> utilisateurs=utilisateurService.getAllUsers();
        List<Utilisateur> commercials = utilisateurs.stream()
                .filter(user -> user.getRole() != Utilisateur.Role.SUPERADMIN)
                .collect(Collectors.toList());


        if(utilisateur!=null && utilisateur.getRole() == Utilisateur.Role.COMMERCIAL) {
            clients = clients.stream()
                    .filter(client -> client.getCommercialAttribue() != null
                            && client.getCommercialAttribue().getId().equals(utilisateur.getId()))
                    .toList();

            commercials=List.of(utilisateur);
        }

        model.addAttribute("clients",clients);
        model.addAttribute("client",new Client());
        model.addAttribute("commercials",commercials);
        model.addAttribute("pageTitle", "MAPRODIS - Clients");
        model.addAttribute("view","customer");

        return "layout";
    }

    @PostMapping("/save")
    public String saveClient(@ModelAttribute("client") Client client,
                             BindingResult result, RedirectAttributes redirectAttributes,
                             @AuthenticationPrincipal Utilisateur utilisateur) {

        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("toastMessage", "Une erreur s'est produite !");
            redirectAttributes.addFlashAttribute("toastType", "danger");
            return "redirect:/clients";
        }

        if (client.getId() != null) {
            Client existing = clientService.findById(client.getId());
            existing.setNom(client.getNom());
            existing.setEmail(client.getEmail());
            existing.setTelephone(client.getTelephone());
            existing.setAdresse(client.getAdresse());
            existing.setCommercialAttribue(client.getCommercialAttribue());
            existing.setMontantTotalAchats(client.getMontantTotalAchats());
            existing.setDateDernierAchat(client.getDateDernierAchat());
            existing.setStatut(client.getStatut());
            clientService.save(existing);

            redirectAttributes.addFlashAttribute("toastMessage", "Client mis à jour avec succès !");
            Activite modification = new Activite(
                    "Client modifié: "+existing.getNom(),
                    new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                    "bi bi-pencil-square",
                    "bg-warning text-dark",
                    utilisateur
            );
            activiteService.saveActivite(modification);
        } else {
            client.setDateCreation(LocalDate.now());
            clientService.save(client);
            redirectAttributes.addFlashAttribute("toastMessage", "Client créé avec succès !");
            Activite creation = new Activite(
                    "Nouveau client créé: "+client.getNom() ,
                    new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                    "bi bi-person-plus",
                    "bg-success text-white",
                    utilisateur
            );
            activiteService.saveActivite(creation);
        }
        redirectAttributes.addFlashAttribute("toastType", "success");
        return "redirect:/clients";
    }

    @GetMapping("/api/edit/{id}")
    @ResponseBody
    public ResponseEntity<Client> getClientById(@PathVariable UUID id) {
        Client client = clientService.findById(id);
        return (client == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(client);
    }

    @GetMapping("/delete/{id}")
    public String deleteClient(@PathVariable UUID id, RedirectAttributes redirectAttributes,
                               @AuthenticationPrincipal Utilisateur utilisateur) {
        Client client = clientService.findById(id);
        clientService.deleteById(id);
        redirectAttributes.addFlashAttribute("toastMessage", "Client supprimé avec succès !");
        redirectAttributes.addFlashAttribute("toastType", "success");
        Activite suppression = new Activite(
                "Client supprimé: "+client.getNom(),
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                "bi bi-person-x",
                "bg-danger text-white",
                utilisateur
        );
        activiteService.saveActivite(suppression);
        return "redirect:/clients";
    }
}

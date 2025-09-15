package com.asdigits.businessapp.ricemanager.controller;

import com.asdigits.businessapp.ricemanager.model.Activite;
import com.asdigits.businessapp.ricemanager.model.Client;
import com.asdigits.businessapp.ricemanager.model.Relance;
import com.asdigits.businessapp.ricemanager.model.Utilisateur;
import com.asdigits.businessapp.ricemanager.service.ActiviteService;
import com.asdigits.businessapp.ricemanager.service.ClientService;
import com.asdigits.businessapp.ricemanager.service.RelanceService;
import org.springframework.beans.factory.annotation.Autowired;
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

@Controller
@RequestMapping("/relances")
public class RelanceController {

    @Autowired
    RelanceService relanceService;

    @Autowired
    ClientService clientService;

    @Autowired
    ActiviteService activiteService;


    @GetMapping
    public String relance(Model model,@AuthenticationPrincipal Utilisateur utilisateur){
        List<Relance> relances=relanceService.findAll();

        if(utilisateur!=null && utilisateur.getRole() == Utilisateur.Role.COMMERCIAL) {
            relances = relances.stream()
                    .filter(relance -> relance.getAttribueA() != null
                            && relance.getAttribueA().getId().equals(utilisateur.getId()))
                    .toList();
        }

        model.addAttribute("nbARelance", relances.stream().filter(r -> r.getStatut() == Relance.StatutRelance.A_RELANCER).count());
        model.addAttribute("nbEnCours", relances.stream().filter(r -> r.getStatut() == Relance.StatutRelance.EN_ATTENTE).count());
        model.addAttribute("nbComplete", relances.stream().filter(r -> r.getStatut() == Relance.StatutRelance.TERMINEE).count());

        model.addAttribute("relances",relances);
        model.addAttribute("view","reminders");
        model.addAttribute("pageTitle", "MAPRODIS - Relances");

        return "layout";
    }


    @PostMapping("/{id}/update-status")
    public String majRelance(@PathVariable UUID id,
                             @RequestParam String newStatus,
                             RedirectAttributes redirectAttributes,@AuthenticationPrincipal Utilisateur utilisateur){


        Relance existing = relanceService.findById(id);
        existing.setStatut(Relance.StatutRelance.valueOf(newStatus));
        if(newStatus.equalsIgnoreCase("TERMINEE")) {
            existing.setTermineeLe(LocalDate.now());
            existing.setTermineePar(utilisateur);
        }
        relanceService.save(existing);
        Activite activite = new Activite(
                    "Relance démarrée pour la vente : " + existing.getVente().getNumVente(),
                    new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                    "bi bi-play",
                    "bg-warning text-dark",
                    utilisateur
        );
        activiteService.saveActivite(activite);

        redirectAttributes.addFlashAttribute("toastType", "success");
        redirectAttributes.addFlashAttribute("toastMessage", "Statut de la relance mis à jour !");

        return "redirect:/relances";
    }


}

package com.asdigits.businessapp.ricemanager.controller;

import com.asdigits.businessapp.ricemanager.model.*;
import com.asdigits.businessapp.ricemanager.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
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

@Controller
@RequestMapping("/ventes")
public class VenteController {
    @Autowired
    ClientService clientService;
    @Autowired
    VenteService venteService;
    @Autowired
    ProduitService produitService;

    @Autowired
    UtilisateurService utilisateurService;

    @Autowired
    ActiviteService activiteService;

    @GetMapping
    public String listeVentes(Model model,@AuthenticationPrincipal Utilisateur utilisateur) {
        List<Vente> ventes = venteService.findAll();

        //model.addAttribute("ventes", ventes);
        if(utilisateur!=null && utilisateur.getRole() == Utilisateur.Role.COMMERCIAL) {
            ventes = ventes.stream()
                    .filter(vente -> vente.getCommercial() != null
                            && vente.getCommercial().getId().equals(utilisateur.getId()))
                    .toList();
        }

        //model.addAttribute("recherche", recherche);
        //model.addAttribute("date", date);
        model.addAttribute("clients", clientService.findAll());
        model.addAttribute("produits", produitService.findAll());
        model.addAttribute("ventes", ventes);
        model.addAttribute("vente", new Vente());
        model.addAttribute("view", "sales");

        model.addAttribute("pageTitle", "MAPRODIS - Ventes");
        return "layout";
    }

    @PostMapping("/save")
    public String saveVente(@ModelAttribute("vente") Vente vente,
                            BindingResult result, RedirectAttributes redirectAttributes,
                            @AuthenticationPrincipal Utilisateur utilisateur) {

        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("toastMessage", "Une erreur est survenue !");
            redirectAttributes.addFlashAttribute("toastType", "danger");
            return "redirect:/ventes";
        }

        if (vente.getId() != null) {
            Vente existing = venteService.findById(vente.getId());
            existing.setClient(vente.getClient());
            existing.setMontantTotal(vente.getMontantTotal());
            existing.setDateVente(vente.getDateVente());
            existing.setCommercial(vente.getCommercial());
            existing.setDateRelance(vente.getDateRelance());
            existing.setNumVente(vente.getNumVente());
            existing.setNotes(vente.getNotes());
            venteService.save(existing);

            Activite modificationVente = new Activite(
                    "Vente modifiée : " + existing.getNumVente(),
                    new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                    "bi bi-pencil-square",     // icône modification
                    "bg-warning text-dark",    // orange/jaune
                    utilisateur
            );
            activiteService.saveActivite(modificationVente);
            redirectAttributes.addFlashAttribute("toastMessage", "Vente mise à jour avec succès !");
            redirectAttributes.addFlashAttribute("toastType", "success");
        } else {
            vente.setNumVente(new SimpleDateFormat("yyyymmddhhmmss").format(new Date()));
            vente.setCommercial(utilisateur);
            venteService.saveVente(vente);
            Activite creationVente = new Activite(
                    "Nouvelle vente créée : " + vente.getNumVente(),
                    new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                    "bi bi-cart-check",        // icône panier validé
                    "bg-success text-white",   // vert succès
                    utilisateur
            );
            activiteService.saveActivite(creationVente);
            redirectAttributes.addFlashAttribute("toastMessage", "Vente créée avec succès !");
            redirectAttributes.addFlashAttribute("toastType", "success");
        }
        return "redirect:/ventes";
    }

    @GetMapping(value = "/api/{id}",produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<Vente> getVenteById(@PathVariable UUID id) {
        Vente vente = venteService.findById(id);

        if (vente == null) {
            return ResponseEntity.notFound().build();
        }
        System.out.println(ResponseEntity.ok(vente));
        return ResponseEntity.ok(vente);
    }


    @GetMapping("/delete/{id}")
    public String deleteVente(@PathVariable UUID id, RedirectAttributes redirectAttributes,
                              @AuthenticationPrincipal Utilisateur utilisateur) {
        Vente vente = venteService.findById(id);
        venteService.deleteById(id);
        Activite suppressionVente = new Activite(
                "Vente supprimée : " + vente.getNumVente(),
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                "bi bi-x-circle",          // icône suppression
                "bg-danger text-white",    // rouge
                utilisateur
        );
        activiteService.saveActivite(suppressionVente);
        redirectAttributes.addFlashAttribute("toastMessage", "Vente supprimée avec succès !");
        redirectAttributes.addFlashAttribute("toastType", "success");
        return "redirect:/ventes";
    }


}

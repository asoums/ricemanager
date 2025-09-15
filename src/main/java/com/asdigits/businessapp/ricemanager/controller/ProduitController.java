package com.asdigits.businessapp.ricemanager.controller;

import com.asdigits.businessapp.ricemanager.model.Activite;
import com.asdigits.businessapp.ricemanager.model.Produit;
import com.asdigits.businessapp.ricemanager.model.Utilisateur;
import com.asdigits.businessapp.ricemanager.service.ActiviteService;
import com.asdigits.businessapp.ricemanager.service.ProduitService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static java.time.LocalTime.now;

@Controller
@RequestMapping("/produits")
public class ProduitController {

    @Autowired
    ProduitService produitService;

    @Autowired
    ActiviteService activiteService;

    @GetMapping
    public String listProducts(Model model) {
        List<Produit> allProducts = produitService.findAll();

        model.addAttribute("products", allProducts);
        model.addAttribute("riceTypes", getCommonRiceTypes());
        model.addAttribute("weights", List.of(5, 10, 15, 20, 25, 30, 40, 50));
        model.addAttribute("reminderDays", List.of(15, 30, 45, 60, 90));

        List<Produit> produitsActifs = allProducts.stream()
                .filter(p -> p.getStatut() == Produit.Statut.ACTIF)
                .collect(Collectors.toList());

        List<Produit> produitsInactifs = allProducts.stream()
                .filter(p -> p.getStatut() == Produit.Statut.INACTIF)
                .collect(Collectors.toList());

        model.addAttribute("productsInactifs", produitsInactifs);
        model.addAttribute("productsActifs", produitsActifs);

        // Donnees pour la modal
        model.addAttribute("product", new Produit());
        model.addAttribute("pageTitle", "MAPRODIS - Produits");
        model.addAttribute("view","product");

        return "layout";
    }


    @PostMapping("/save")
    public String saveProduct(@ModelAttribute("product") Produit product, BindingResult result,
                              RedirectAttributes redirectAttributes, @AuthenticationPrincipal Utilisateur utilisateur) {

        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("toastMessage", "Une erreur s'est produit !");
            redirectAttributes.addFlashAttribute("toastType", "danger");
            return "redirect:/produits";
        }

        if (product.getId() != null) {
            Produit produit=produitService.findById(product.getId());
            produit.setNom(product.getNom());
            produit.setDescription(product.getDescription());
            produit.setJoursRelance(product.getJoursRelance());
            produit.setStatut(product.getStatut());
            produit.setPrixParKg(product.getPrixParKg());
            produit.setPoids(product.getPoids());
            produit.setTypeRiz(product.getTypeRiz());
            produit.setStatut(product.getStatut());
            produitService.save(produit);
            Activite modificationProduit = new Activite(
                    "Produit modifié: " + product.getNom(),
                    new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                    "bi bi-pencil-square",
                    "bg-warning text-dark",
                    utilisateur
            );
            activiteService.saveActivite(modificationProduit);


            redirectAttributes.addFlashAttribute("toastMessage", "Produit mis à jour avec succès !");
            redirectAttributes.addFlashAttribute("toastType", "success");
        } else {
            produitService.save(product);
            Activite creationProduit = new Activite(
                    "Nouveau produit créé: " + product.getNom(),
                    new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                    "bi bi-box-seam",
                    "bg-success text-white",
                    utilisateur
            );

            activiteService.saveActivite(creationProduit);
            redirectAttributes.addFlashAttribute("toastMessage", "Produit créé avec succès !");
            redirectAttributes.addFlashAttribute("toastType", "success");
        }
        return "redirect:/produits";
    }


    @GetMapping("/api/edit/{id}")
    @ResponseBody
    public ResponseEntity<Produit> getProductById(@PathVariable UUID id) {
        Produit produit = produitService.findById(id);
        if (produit == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(produit);
    }



    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable UUID id,RedirectAttributes redirectAttributes,
                                @AuthenticationPrincipal Utilisateur utilisateur) {
        Produit produit = produitService.findById(id);
        produitService.deleteById(id);
        Activite suppressionProduit = new Activite(
                "Produit supprimé: " + produit.getNom(),
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                "bi bi-x-circle",          // icône suppression
                "bg-danger text-white",    // rouge
                utilisateur
        );
        activiteService.saveActivite(suppressionProduit);
        redirectAttributes.addFlashAttribute("toastMessage", "Produit supprimé avec succès !");
        redirectAttributes.addFlashAttribute("toastType", "success");
        return "redirect:/produits";
    }

    /*@GetMapping("/edit/{id}")
    public String editProduct(@PathVariable UUID id, Model model) {
        Produit product = produitService.findById(id);
        if (product==null) {
            return "redirect:/product";
        }
        model.addAttribute("product", product);
        model.addAttribute("riceTypes", getCommonRiceTypes());
        model.addAttribute("weights", List.of(5, 10, 15, 20, 25, 30, 40, 50));
        model.addAttribute("reminderDays", List.of(15, 30, 45, 60, 90));

        model.addAttribute("view", "reminders");

        return "layout";
    }*/


    private List<String> getCommonRiceTypes() {
        return List.of("Riz Local");
        /*List.of(
                "Basmati", "Jasmine", "Long Grain White", "Short Grain White",
                "Brown Rice", "Wild Rice", "Arborio", "Sushi Rice",
                "Black Rice", "Red Rice"
        );*/
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public Produit getProduct(@PathVariable UUID id, Model model) {
        return produitService.findById(id);
    }
}

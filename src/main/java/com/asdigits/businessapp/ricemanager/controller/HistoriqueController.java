package com.asdigits.businessapp.ricemanager.controller;

import com.asdigits.businessapp.ricemanager.model.Activite;
import com.asdigits.businessapp.ricemanager.service.ActiviteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/activites")
public class HistoriqueController {
    @Autowired
    ActiviteService activiteService;

    @GetMapping()
    public String dashboard(Model model) {
        List<Activite> activities = activiteService.getAllActivites();
        model.addAttribute("activities", activities);
        model.addAttribute("view","recent-activity");
        model.addAttribute("pageTitle", "MAPRODIS - Historique");
        return "layout";
    }
}

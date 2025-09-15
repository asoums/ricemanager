package com.asdigits.businessapp.ricemanager.service;


import com.asdigits.businessapp.ricemanager.model.Utilisateur;
import com.asdigits.businessapp.ricemanager.repo.UtilisateurRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UtilisateurService {

    @Autowired
    UtilisateurRepo utilisateurRepo;

    public List<Utilisateur> getAllUsers(){
        return utilisateurRepo.findAll();
    }

    public void save(Utilisateur utilisateur){
        utilisateurRepo.save(utilisateur);
    }

    public List<Utilisateur> getAllCommercial(){
        return utilisateurRepo.findByRole(Utilisateur.Role.COMMERCIAL);
    }

    public List<Utilisateur> getNbUtilisateurActif(){ return utilisateurRepo.findUtilisateursByActif(true);}
    public List<Utilisateur> getNbUtilisateurInactif(){ return utilisateurRepo.findUtilisateursByActif(false);}

    public Utilisateur findByUsername(String username) {
        return utilisateurRepo.findByUsernameAndActifIsTrue(username).orElse(null);
    }

    public Utilisateur findById(UUID id) {
        return utilisateurRepo.getById(id);
    }

    public void deleteById(UUID id) {
        utilisateurRepo.deleteById(id);
    }
}

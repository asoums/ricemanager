package com.asdigits.businessapp.ricemanager.service;


import com.asdigits.businessapp.ricemanager.model.Produit;
import com.asdigits.businessapp.ricemanager.repo.ProduitRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProduitService {
    @Autowired
    ProduitRepo produitRepo;

    public List<Produit> findAll() {
        return produitRepo.findAll();
    }

    public Produit findById(UUID id) {
        return produitRepo.findById(id).orElse(null);
    }
    public Produit save(Produit produit){
        return produitRepo.save(produit);
    }

    public void deleteById(UUID id) {
        produitRepo.deleteById(id);
    }

    public List<Produit> findByStatut(String statut) {
        return produitRepo.findByStatut(statut);
    }
}

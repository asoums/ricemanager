package com.asdigits.businessapp.ricemanager.service;


import com.asdigits.businessapp.ricemanager.model.Activite;
import com.asdigits.businessapp.ricemanager.repo.ActiviteRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ActiviteService {
    @Autowired
    ActiviteRepo activiteRepo;

    public List<Activite> getAllActivites() {
        return  activiteRepo.findAllByOrderByTimeDesc();
    }

    public Activite getActiviteById(UUID id) {
        return activiteRepo.findById(id).orElse(null);
    }

    public Activite saveActivite(Activite activite) {
        return activiteRepo.save(activite);
    }
}

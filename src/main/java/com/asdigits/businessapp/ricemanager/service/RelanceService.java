package com.asdigits.businessapp.ricemanager.service;

import com.asdigits.businessapp.ricemanager.model.Activite;
import com.asdigits.businessapp.ricemanager.model.ApplicationConfig;
import com.asdigits.businessapp.ricemanager.model.Relance;
import com.asdigits.businessapp.ricemanager.repo.ApplicationConfigRepo;
import com.asdigits.businessapp.ricemanager.repo.RelanceRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class RelanceService {

    @Autowired
    RelanceRepo relanceRepo;

    @Autowired
    ApplicationConfigService applicationConfigService;

    @Autowired
    EmailService emailService;


    public List<Relance> findAll() {
        return relanceRepo.findAll();
    }

    @Transactional
    public void verifierRelances() {
        List<Relance> relances = relanceRepo.findAllByStatut(Relance.StatutRelance.ENREGISTRER);

        LocalDate today = LocalDate.now();
        int joursAvant = applicationConfigService.getJoursAvantRelance();
        for (Relance r : relances) {
            if (today.isAfter(r.getDateProgrammee().minusDays(joursAvant))) {
                r.setStatut(Relance.StatutRelance.A_RELANCER);
                relanceRepo.save(r);
                if(r.getAttribueA()!=null && r.getAttribueA().getEmail()!=null) {
                    emailService.sendMail(r,r.getAttribueA().getEmail());
                }
                emailService.sendMailDiffusion(r,applicationConfigService.getEmails());
            }
        }
    }

    public Relance findById(UUID id) {
        return relanceRepo.findById(id).orElse(null);
    }

    public Relance save(Relance relance) {
        return relanceRepo.save(relance);
    }

}

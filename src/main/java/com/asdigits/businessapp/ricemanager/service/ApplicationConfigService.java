package com.asdigits.businessapp.ricemanager.service;

import com.asdigits.businessapp.ricemanager.model.ApplicationConfig;
import com.asdigits.businessapp.ricemanager.model.Vente;
import com.asdigits.businessapp.ricemanager.repo.ApplicationConfigRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ApplicationConfigService {

    @Autowired
    private ApplicationConfigRepo repository;


    public int getJoursAvantRelance() {
        return repository.findByCle("relance.jours")
                .map(ApplicationConfig::getJoursAvantRelance)
                .orElse(0);
    }

    public String getEmails() {
        return repository.findByCle("relance.jours")
                .map(ApplicationConfig::getEmailsDiffussion)
                .orElse("");
    }

    public void updateJoursAvantRelance(int jours,String emails) {
        ApplicationConfig config = repository.findByCle("relance.jours")
                .orElseGet(() -> {
                    ApplicationConfig c = new ApplicationConfig();
                    c.setCle("relance.jours");
                    c.setDescription("Nombre de jours avant la date de relance pour déclencher un rappel");
                    return c;
                });
        config.setJoursAvantRelance(jours);
        config.setEmailsDiffussion(emails);
        repository.save(config);
    }

    public boolean doitRelancer(Vente vente) {
        int joursAvant = getJoursAvantRelance();
        LocalDate seuil = vente.getDateRelance().minusDays(joursAvant);
        return !LocalDate.now().isBefore(seuil);
    }
}


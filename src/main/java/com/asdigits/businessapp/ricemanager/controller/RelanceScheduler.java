package com.asdigits.businessapp.ricemanager.controller;

import com.asdigits.businessapp.ricemanager.service.RelanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class RelanceScheduler {

    @Autowired
    private RelanceService relanceService;


    @Scheduled(cron = "0 * * * * ?")
    public void checkRelances() {
        relanceService.verifierRelances();
        System.out.println("Scheduler : vérification des relances effectuée à " + LocalDateTime.now());
    }

}


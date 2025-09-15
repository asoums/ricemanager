package com.asdigits.businessapp.ricemanager.repo;

import com.asdigits.businessapp.ricemanager.model.Utilisateur;
import com.asdigits.businessapp.ricemanager.service.ApplicationConfigService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class Initialisation {
    @Autowired
    private UtilisateurRepo userRepository;

    @Autowired
    private ApplicationConfigService applicationConfigService;


    @PostConstruct
    public void initSuperAdmin() {
        if (userRepository.findByUsernameAndActifIsTrue("admin").isEmpty()) {
            Utilisateur superAdmin = new Utilisateur();
            superAdmin.setNom("Super Admin");
            superAdmin.setUsername("admin");
            superAdmin.setPassword(new BCryptPasswordEncoder(12).encode("12345678"));
            superAdmin.setRole(Utilisateur.Role.SUPERADMIN);
            superAdmin.setTelephone("00000000");
            superAdmin.setActif(true);
            userRepository.save(superAdmin);
            applicationConfigService.updateJoursAvantRelance(7,"");
        }
    }
}

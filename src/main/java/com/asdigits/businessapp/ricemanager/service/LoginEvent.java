package com.asdigits.businessapp.ricemanager.service;

import com.asdigits.businessapp.ricemanager.model.Activite;
import com.asdigits.businessapp.ricemanager.model.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@Component
public class LoginEvent  implements AuthenticationSuccessHandler {

    @Autowired
    ActiviteService activiteService;

    @Autowired
    UtilisateurService utilisateurService;


    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        org.springframework.security.core.Authentication authentication)
            throws IOException{

        String username = authentication.getName();
        Utilisateur utilisateur = utilisateurService.findByUsername(username);

        String ip = request.getRemoteAddr();

        Activite connexionUser = new Activite(
                "Utilisateur connecté : " + utilisateur.getUsername(),
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                "bi bi-box-arrow-in-right",
                "bg-success text-white",
                utilisateur
        );

        activiteService.saveActivite(connexionUser);

        String redirectUrl = request.getContextPath() + "/";
        response.sendRedirect(redirectUrl);
    }
}

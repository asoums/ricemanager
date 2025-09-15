package com.asdigits.businessapp.ricemanager.service;

import com.asdigits.businessapp.ricemanager.model.Activite;
import com.asdigits.businessapp.ricemanager.model.Utilisateur;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;


@Component
public class LogoutEvent  implements LogoutSuccessHandler {

    @Autowired
    ActiviteService activiteService;


    @Override
    public void onLogoutSuccess(HttpServletRequest request,
                                HttpServletResponse response,
                                Authentication authentication) throws IOException, ServletException {
        if (authentication != null) {
            Utilisateur user = (Utilisateur) authentication.getPrincipal();

            Activite deconnexionUser = new Activite(
                    "Utilisateur déconnecté : " + user.getUsername(),
                    new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                    "bi bi-box-arrow-right",
                    "bg-secondary text-white",
                    user
            );
            activiteService.saveActivite(deconnexionUser);
        }

        String redirectUrl = request.getContextPath() + "/";
        response.sendRedirect(redirectUrl);
    }
}

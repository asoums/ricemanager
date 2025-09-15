package com.asdigits.businessapp.ricemanager.repo;

import com.asdigits.businessapp.ricemanager.model.Utilisateur;
import jakarta.persistence.EnumType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UtilisateurRepo extends JpaRepository<Utilisateur, UUID> {

    Optional<Utilisateur> findByUsernameAndActifIsTrue(String username);

    Optional<Utilisateur> findByUsernameOrTelephone(String username, String telephone);

    List<Utilisateur> findByRole(Utilisateur.Role role);

    List<Utilisateur> findUtilisateursByActif(Boolean actif);
}

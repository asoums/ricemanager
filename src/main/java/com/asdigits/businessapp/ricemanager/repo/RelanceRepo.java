package com.asdigits.businessapp.ricemanager.repo;

import com.asdigits.businessapp.ricemanager.model.Relance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface RelanceRepo extends JpaRepository<Relance, UUID> {


    List<Relance> findAllByStatut(Relance.StatutRelance statutRelance);

    @Query("SELECT r.statut, COUNT(r) FROM Relance r GROUP BY r.statut")
    List<Object[]> countRelancesParStatut();
}

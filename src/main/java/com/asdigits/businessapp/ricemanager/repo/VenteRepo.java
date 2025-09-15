package com.asdigits.businessapp.ricemanager.repo;

import com.asdigits.businessapp.ricemanager.model.Vente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface VenteRepo extends JpaRepository<Vente, UUID> {

    List<Vente> findByDateVenteBetween(LocalDate start, LocalDate end);

   /* @Query("SELECT FUNCTION('to_char', v.dateVente, 'YYYY-MM') as mois, COUNT(v) " +
            "FROM Vente v GROUP BY FUNCTION('to_char', v.dateVente, 'YYYY-MM') ORDER BY mois")
    List<Object[]> countVentesParMois();*/


    // --- 1. Nombre de ventes par mois (agrégé par dateVente)
    @Query("SELECT MONTH(v.dateVente), COUNT(v) " +
            "FROM Vente v " +
            "GROUP BY MONTH(v.dateVente) " +
            "ORDER BY MONTH(v.dateVente)")
    List<Object[]> countVentesParMois();

    // --- 2. Montant total par mois
    @Query("SELECT MONTH(v.dateVente), SUM(v.montantTotal) " +
            "FROM Vente v " +
            "GROUP BY MONTH(v.dateVente) " +
            "ORDER BY MONTH(v.dateVente)")
    List<Object[]> sumMontantParMois();

    // --- 3. Nombre de ventes par commercial
    @Query("SELECT v.commercial.nom, COUNT(v) " +
            "FROM Vente v " +
            "GROUP BY v.commercial.nom")
    List<Object[]> countVentesParCommercial();

    // --- 4. Nombre de ventes par produit (en passant par VenteProduit)
    @Query("SELECT vp.produit.nom, SUM(vp.quantite) " +
            "FROM VenteProduit vp " +
            "GROUP BY vp.produit.nom " +
            "ORDER BY vp.produit.nom")
    List<Object[]> countVentesParProduit();
}

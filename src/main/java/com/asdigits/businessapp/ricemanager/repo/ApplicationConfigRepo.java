package com.asdigits.businessapp.ricemanager.repo;

import com.asdigits.businessapp.ricemanager.model.ApplicationConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ApplicationConfigRepo extends JpaRepository<ApplicationConfig, Long> {
    Optional<ApplicationConfig> findByCle(String cle);
}
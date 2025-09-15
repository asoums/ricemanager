package com.asdigits.businessapp.ricemanager.repo;

import com.asdigits.businessapp.ricemanager.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ClientRepo extends JpaRepository<Client,UUID> {
}

package com.asdigits.businessapp.ricemanager.repo;

import com.asdigits.businessapp.ricemanager.model.Activite;
import org.springframework.data.repository.CrudRepository;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.UUID;


@RequestMapping
public interface ActiviteRepo extends CrudRepository<Activite, UUID> {

    List<Activite> findAllByOrderByTimeDesc();
}

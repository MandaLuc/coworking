package com.itu.working.repository;

import com.itu.working.model.ConfigurationHoraire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConfigurationHoraireRepository extends JpaRepository<ConfigurationHoraire,Integer> {

}

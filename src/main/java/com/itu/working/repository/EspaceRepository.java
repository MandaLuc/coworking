package com.itu.working.repository;

import com.itu.working.model.Espace;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EspaceRepository extends JpaRepository<Espace,Integer> {
    List<Espace> findAllByOrderByIdEspaceAsc(); // Tri décroissant par idEspace
}

package com.itu.working.repository;

import com.itu.working.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur,Integer> {
    public Optional<Utilisateur> findByEmailAndPassword(String email, String password);
}

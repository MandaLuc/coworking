package com.itu.working.service;

import com.itu.working.model.Utilisateur;
import com.itu.working.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UtilisateurService {
    UtilisateurRepository utilisateurRepository;
    public UtilisateurService(UtilisateurRepository utilisateurRepository){
        this.utilisateurRepository=utilisateurRepository;

    }
    public Optional<Utilisateur> findByEmailAndPassword(String email, String password){
        return this.utilisateurRepository.findByEmailAndPassword(email,password);
    }
}

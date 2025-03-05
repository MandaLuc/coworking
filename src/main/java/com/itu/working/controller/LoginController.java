package com.itu.working.controller;

import com.itu.working.model.Utilisateur;
import com.itu.working.service.UtilisateurService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Optional;

@Controller
public class LoginController {
    UtilisateurService utilisateurService;
    public LoginController(UtilisateurService utilisateurService){
        this.utilisateurService=utilisateurService;
    }


    @GetMapping("/auth")
    public String pageLogin(){
        return "authentification/login";
    }



    @PostMapping("/login")
    public String login(String email, String password, Model model, HttpSession session){
        Optional<Utilisateur> utilisateur=this.utilisateurService.findByEmailAndPassword(email, password);
        if (utilisateur.isEmpty()){
            model.addAttribute("error", "Email ou mot de passe incorrect !");
            return "authentification/login";
        }
        System.out.println(utilisateur.get().getEmail());
        session.setAttribute("utilisateur", utilisateur.get());
        return "redirect:auth";
    }
}

package com.itu.working.controller;

import com.itu.working.Dto.ChiffreAffaire;
import com.itu.working.service.ReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ReservationController {
    ReservationService reservationService;
    public ReservationController(ReservationService reservationService){
        this.reservationService=reservationService;
    }
    @GetMapping("/reservation/dashboard")
    public String dashBoard(Model model){
        model.addAttribute("chiffreAffaires",new ArrayList<ChiffreAffaire>());
        return "admin/index";
    }

    @GetMapping("/reservation/chiffreAffaire/dates")
    public String getChiffreAffairesDates(@RequestParam(value = "dateDebut", required = false) String dateDebutStr,
                                          @RequestParam(value = "dateFin", required = false) String dateFinStr,
                                          Model model) {
        LocalDate dateDebut;
        LocalDate dateFin;

        try {
            dateDebut = (dateDebutStr != null && !dateDebutStr.isEmpty()) ? LocalDate.parse(dateDebutStr) : LocalDate.now();
            dateFin = (dateFinStr != null && !dateFinStr.isEmpty()) ? LocalDate.parse(dateFinStr) : LocalDate.now();
        } catch (Exception e) {
            model.addAttribute("error", "Format de date invalide");
            return "admin/index";
        }

        List<ChiffreAffaire> chiffreAffaires = reservationService.getChiffreAffaires(dateDebut, dateFin);
        ChiffreAffaire chiffreAffaire=this.reservationService.getChiffreAffaires();
        model.addAttribute("chiffreAffaires", chiffreAffaires);
        model.addAttribute("chiffreAffaire",chiffreAffaire);
        model.addAttribute("crenaux",this.reservationService.topCrenaux());

        return "admin/index";
    }

}

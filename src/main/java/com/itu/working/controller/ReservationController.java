package com.itu.working.controller;

import com.itu.working.Dto.ChiffreAffaire;
import com.itu.working.model.Espace;
import com.itu.working.model.Reservation;
import com.itu.working.service.EspaceService;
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
    EspaceService espaceService;
    public ReservationController(ReservationService reservationService,EspaceService espaceService){
        this.reservationService=reservationService;
        this.espaceService=espaceService;
    }
    @GetMapping("/reservation/dashboard")
    public String dashBoard(Model model){
        ChiffreAffaire chiffreAffaire=this.reservationService.getChiffreAffaires();
        model.addAttribute("chiffreAffaires",new ArrayList<ChiffreAffaire>());
        model.addAttribute("chiffreAffaire",chiffreAffaire);
        model.addAttribute("crenaux",this.reservationService.topCrenaux());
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


//    @GetMapping("/reservation/espace/reservation")
//    public String espaceReservations() {
//        // Récupère la liste des espaces
//        List<Espace> espaces = this.espaceService.findAllOrderById();
//
//        // Parcours chaque espace
//        for (Espace espace : espaces) {
//            // Imprime l'ID de l'espace
//            System.out.println("ID de l'espace: " + espace.getIdEspace());
//
//            // Récupère les réservations pour cet espace et les trie par heure
//            List<Reservation> reservations = this.reservationService.findByEspaceOrderByHeureAsc(espace);
//
//            // Parcours chaque réservation de cet espace
//            for (Reservation reservation : reservations) {
//                // Imprime l'ID de la réservation et l'heure de début
//                System.out.println("    ID de la réservation: " + reservation.getIdReservation());
//                System.out.println("    Heure de début: " + reservation.getHeureDebut());
//            }
//        }
//
//        return "redirect:/reservation/dashboard";
//    }


}

package com.itu.working.controller;

import com.itu.working.Dto.SituationEspace;
import com.itu.working.model.ConfigurationHoraire;
import com.itu.working.service.ConfigurationHoraireService;
import com.itu.working.service.ReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.List;

@Controller
public class ClientController {
    ReservationService reservationService;
    ConfigurationHoraireService configurationHoraireService;
    public ClientController(ReservationService reservationService,ConfigurationHoraireService configurationHoraireService){
        this.reservationService=reservationService;
        this.configurationHoraireService=configurationHoraireService;
    }

    @GetMapping("/client/reservations")
    public String listReservations(Model model){
        List<SituationEspace> situationEspaces=this.reservationService.getSituationEspace(LocalDate.of(2024,03,07));
        ConfigurationHoraire configurationHoraire=this.configurationHoraireService.getConfigurationHoraire();
        model.addAttribute("configurationHoraire",configurationHoraire);
        model.addAttribute("situationEspaces",situationEspaces);
        return "client/index";

    }
}

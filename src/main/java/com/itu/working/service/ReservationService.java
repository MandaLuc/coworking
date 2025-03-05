package com.itu.working.service;

import com.itu.working.Dto.ChiffreAffaire;
import com.itu.working.Dto.Crenaux;
import com.itu.working.constante.Code;
import com.itu.working.model.Reservation;
import com.itu.working.model.StatusReservation;
import com.itu.working.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.sql.Time;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationService {
    StatusReservationService statusReservationService;
    ReservationRepository reservationRepository;
    public ReservationService(StatusReservationService statusReservationService,ReservationRepository reservationRepository){
        this.statusReservationService=statusReservationService;
        this.reservationRepository=reservationRepository;
    }
    public List<ChiffreAffaire> getChiffreAffaires(LocalDate dateDebut ,LocalDate dateFin){
        List<Reservation> reservations=this.reservationRepository.findAll();
        List<ChiffreAffaire> chiffreAffaires=new ArrayList<>();
        while (!dateDebut.isAfter(dateFin)){
            double payee=0;
            double apayee=0;
            for (int i = 0; i <reservations.size() ; i++) {
                Reservation reservation=reservations.get(i);
                System.out.println("id reservation :"+reservation.getIdReservation());
                StatusReservation statusReservation=this.statusReservationService.getBeforeDateLastStatus(reservation,dateDebut);
                if(statusReservation!=null && statusReservation.getDateHeureReservation().toLocalDate().equals(dateDebut) && statusReservation.getStatus().getCode().equals(Code.PAYEE)  ){
                    payee+=reservation.getTotal();
                }
                if(statusReservation!=null && statusReservation.getStatus().getCode().equals(Code.APAYEE)){
                    System.out.println();
                    apayee+=reservation.getTotal();

                }
            }
            ChiffreAffaire chiffreAffaire=new ChiffreAffaire(payee,apayee,dateDebut);
            chiffreAffaires.add(chiffreAffaire);
            dateDebut = dateDebut.plusDays(1);
        }
        return  chiffreAffaires;
    }
    public ChiffreAffaire getChiffreAffaires(){
        List<Reservation> reservations=this.reservationRepository.findAll();
        double payee=0;
        double apyee=0;
        LocalDate now=LocalDate.now();
        for (int i = 0; i <reservations.size() ; i++) {
            Reservation reservation=reservations.get(i);
            StatusReservation statusReservation=this.statusReservationService.getBeforeDateLastStatus(reservation,now);
            if(statusReservation!=null && statusReservation.getStatus().getCode().equals(Code.PAYEE)){
                payee+=reservation.getTotal();
            }
            if(statusReservation!=null && statusReservation.getStatus().getCode().equals((Code.APAYEE))){
                apyee+=reservation.getTotal();
            }
        }
        return new ChiffreAffaire(payee,apyee,null);
    }

    public List<Crenaux> topCrenaux(){
        List<Object[]> results=this
                .reservationRepository.topCrenaux();
        List<Crenaux> crenauxList=new ArrayList<>();
        for (Object[] result : results) {
            Time heureDebut = (Time) result[0];
            int total = ((Number) result[1]).intValue();
            crenauxList.add(new Crenaux(heureDebut, total));
        }
        return crenauxList;
    }
}

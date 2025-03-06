package com.itu.working.service;

import com.itu.working.model.Reservation;
import com.itu.working.model.StatusReservation;
import com.itu.working.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

@Service
public class StatusReservationService {
    private ReservationRepository reservationRepository;
    public StatusReservationService(ReservationRepository reservationRepository){
        this.reservationRepository=reservationRepository;
    }
    public StatusReservation getLastStatus(List<StatusReservation> statusReservations){
        System.out.println("size :"+statusReservations.size());
        Collections.sort(statusReservations,(a,b) -> {return  b.getDateHeureReservation().compareTo(a.getDateHeureReservation());});
        Collections.sort(statusReservations,(a,b) -> {return  b.getStatus().getCode().compareTo(a.getStatus().getCode());});
        if(!statusReservations.isEmpty()){
            return statusReservations.get(0);
        }
        return null;
    }
    public List<StatusReservation> getLastStatusBeforeDate(Reservation reservation, LocalDate localDate){
        List<StatusReservation> statusReservations=reservation.getStatusReservations();
    System.out.println("liste des status reservations"+statusReservations.size());
        List<StatusReservation> statusReservations1=new ArrayList<>();
        for (StatusReservation statusReservation:statusReservations) {
                System.out.println("date status reservation"+statusReservation.getDateHeureReservation().toLocalDate());
                System.out.println("localdate "+localDate);
                if(!statusReservation.getDateHeureReservation().toLocalDate().isAfter(localDate)){
//                    System.out.println("is before");
                    statusReservations1.add(statusReservation);
                }
        }
        return statusReservations1;
    }

    public  StatusReservation getBeforeDateLastStatus(Reservation reservation,LocalDate localDate){
        List<StatusReservation> reservations=this.getLastStatusBeforeDate(reservation,localDate);
        return  this.getLastStatus(reservations);
    }

}

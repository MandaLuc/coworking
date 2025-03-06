package com.itu.working.service;

import com.itu.working.Dto.ChiffreAffaire;
import com.itu.working.Dto.CouleurHeure;
import com.itu.working.Dto.Crenaux;
import com.itu.working.Dto.SituationEspace;
import com.itu.working.constante.Code;
import com.itu.working.model.ConfigurationHoraire;
import com.itu.working.model.Espace;
import com.itu.working.model.Reservation;
import com.itu.working.model.StatusReservation;
import com.itu.working.repository.ConfigurationHoraireRepository;
import com.itu.working.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class ReservationService {
    StatusReservationService statusReservationService;
    EspaceService espaceService;
    ReservationRepository reservationRepository;
    ConfigurationHoraireService configurationHoraireService;
    public ReservationService(StatusReservationService statusReservationService,ReservationRepository reservationRepository,EspaceService espaceService,ConfigurationHoraireService configurationHoraireService){
        this.statusReservationService=statusReservationService;
        this.reservationRepository=reservationRepository;
        this.espaceService=espaceService;
        this.configurationHoraireService=configurationHoraireService;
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
    public List<Reservation> findByEspaceOrderByHeureAsc(Espace espace,LocalDate date){
        return this.reservationRepository.findByEspaceAndDateDebutOrderByHeureDebutAsc(espace,date);
    }

    public List<SituationEspace> getSituationEspace(LocalDate date){
        List<Espace> espaces=this.espaceService.findAllOrderById();
        List<SituationEspace> situationEspaces=new ArrayList<>();
        for (int i = 0; i <espaces.size() ; i++) {
            List<Reservation> reservations=this.reservationRepository.findByEspaceAndDateDebutOrderByHeureDebutAsc(espaces.get(i),date);
            List<CouleurHeure> couleurHeures=new ArrayList<>();
            for (int j = 0; j <reservations.size() ; j++) {
                StatusReservation statusReservation=this.statusReservationService.getLastStatus(reservations.get(j).getStatusReservations());
                if (statusReservation!=null){
                    getCouleurHeures(couleurHeures,reservations.get(j).getHeureDebut(),reservations.get(j).getDuree(),statusReservation.getStatus().getCode());
                }
            }
            situationEspaces.add(new SituationEspace(espaces.get(i),couleurHeures));
            System.out.println(couleurHeures.size());

        }
        return situationEspaces;
    }
    public void getCouleurHeures(List<CouleurHeure>  couleurHeures,LocalTime time,int duree,Integer code){
        ConfigurationHoraire configurationHoraire=this.configurationHoraireService.getConfigurationHoraire();
        int heureDebutReservation= time.getHour();
        int heureFinReservation=heureDebutReservation+duree;
        for (int i =configurationHoraire.getHeureDebut() ; i <= configurationHoraire.getHeureFin() ; i++) {
            if (i >= heureDebutReservation &&  i < heureFinReservation){
                String nouvelleCouleur = code.equals(Code.PAYEE) ? Code.COULEUR_RED : Code.COULEUR_PURPLE;
                CouleurHeure couleurHeure=getHeureAlreadyThere(couleurHeures,i);
                if(couleurHeure==null){
                    couleurHeures.add(new CouleurHeure(i,nouvelleCouleur));
                }
                else {
                    if(couleurHeure.getCouleur().equals(Code.COULEUR_WHITE)){
                        couleurHeure.setCouleur(nouvelleCouleur);
                    }
                }

            }else {
                CouleurHeure couleurHeure=getHeureAlreadyThere(couleurHeures,i);
                if(couleurHeure==null){
                    couleurHeures.add(new CouleurHeure(i,Code.COULEUR_WHITE));
                }

            }
        }
    }
    public CouleurHeure getHeureAlreadyThere(List<CouleurHeure> couleurHeures,int heure){
        CouleurHeure couleurHeure=null;
        for (int i = 0; i < couleurHeures.size(); i++) {
            if(couleurHeures.get(i).getHeure()==heure){
                couleurHeure=couleurHeures.get(i);
                break;
            }
        }
        return couleurHeure;
    }

//    public HashMap<Integer,String> getMapHeureCouleur(List<CouleurHeure> couleurHeures){
//        HashMap<Integer,String> hashMap=new HashMap<>();
//        for (int i = 0; i <couleurHeures.size() ; i++) {
//            if(c){
//
//            }
//            hashMap.put(couleurHeures.get(i).getHeure(),couleurHeures.get(i).getCouleur());
//
//        }
//
//    }
}

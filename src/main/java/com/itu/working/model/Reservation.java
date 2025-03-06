package com.itu.working.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "reservation")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reservation")
    private Integer idReservation;

    @Column(name = "reference", length = 50)
    private String reference;

    @Column(name = "dateDebut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "heure_debut")
    private LocalTime heureDebut;

    @Column(name = "duree", nullable = false)
    private int duree;

    @Column(name = "total")
    private double total;

    @ManyToOne
    @JoinColumn(name = "id_espace", nullable = false)
    private Espace espace;

    @OneToMany(mappedBy = "reservation",cascade = CascadeType.ALL)
    private List<StatusReservation> statusReservations;

    @OneToMany(mappedBy = "reservation" ,cascade = CascadeType.ALL)
    private List<OptionReservation> optionReservations;

}
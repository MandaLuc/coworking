package com.itu.working.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "status_reservation")
public class StatusReservation {

    @EmbeddedId
    StatusReservationId statusReservationId;

    @ManyToOne
    @MapsId(value = "idReservation")
    @JoinColumn(name = "id_reservation")
    Reservation reservation;

    @ManyToOne
    @MapsId(value = "idStatus")
    @JoinColumn(name = "id_status")
    Status status;

    @Column(name = "date_status_reservation",nullable = false)
    private LocalDateTime dateHeureReservation;
}

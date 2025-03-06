package com.itu.working.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "option_reservation")
public class OptionReservation {
    @EmbeddedId
    OptionReservationId optionReservationId;

    @ManyToOne
    @MapsId("idOption")
    @JoinColumn(name = "id_option")
    private Option option;

    @ManyToOne
    @MapsId("idReservation")
    @JoinColumn(name = "id_reservation")
    private Reservation reservation;
}

package com.itu.working.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OptionReservationId implements Serializable {
    Integer idReservation;
    Integer idOption;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OptionReservationId that = (OptionReservationId) o;
        return Objects.equals(idReservation, that.idReservation) &&
                Objects.equals(idOption, that.idOption);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idReservation, idOption);
    }
}

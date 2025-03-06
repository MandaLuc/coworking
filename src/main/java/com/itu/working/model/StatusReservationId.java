package com.itu.working.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StatusReservationId implements Serializable {
    Integer idReservation;
    Integer idStatus;
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StatusReservationId that = (StatusReservationId) o;
        return Objects.equals(idReservation, that.idReservation) &&
                Objects.equals(idStatus, that.idStatus);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idReservation, idStatus);
    }
}

package com.itu.working.repository;

import com.itu.working.model.StatusReservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatusReservationRepository extends JpaRepository<StatusReservation,Integer> {
}

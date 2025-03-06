package com.itu.working.repository;

import com.itu.working.model.Espace;
import com.itu.working.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation,Integer> {

    @Query(value = "select heure_debut,count(heure_debut) as total from reservation group by heure_debut order by total desc limit 3",nativeQuery = true)
    List<Object[]> topCrenaux();

    List<Reservation> findByEspaceAndDateDebutOrderByHeureDebutAsc(Espace espace, LocalDate date);

}

package com.itu.working.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "espace")
public class Espace {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_espace")
    private Integer idEspace;

    @Column(name = "nom_espace", nullable = false, length = 50)
    private String nomEspace;

    @Column(name = "prix", nullable = false)
    private double prixHeure;

    @OneToMany(mappedBy = "espace",cascade = CascadeType.ALL)
    List<Reservation> reservations;
    // Getters and Setters
}
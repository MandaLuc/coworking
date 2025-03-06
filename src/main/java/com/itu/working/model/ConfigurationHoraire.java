package com.itu.working.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "configuration_horaire")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ConfigurationHoraire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_configuration_horaire")
    private Integer idConfigurationHoraire;

    @Column(name = "heure_debut",nullable = false)
    private Integer heureDebut;

    @Column(name = "heure_fin",nullable = false)
    private Integer heureFin;

}

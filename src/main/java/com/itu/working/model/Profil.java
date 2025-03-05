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
@Table(name = "profil")
public class Profil {
    @Id
    @Column(name = "id_profil")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer idProfil;

    @Column(name = "profil",unique = false,nullable = false,length = 255)
    String profil;

}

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
@Table(name = "utilisateur")
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_utilisateur")
    Integer idUtilisateur;

    @Column(name = "telephone",unique = true,nullable = false,length = 10)
    String telephone;
    @Column(name = "email",unique = true,nullable = false,length = 255)
    String email;

    @Column(name = "password",unique = false,nullable = false,length = 255)
    String password;

    @JoinColumn(name = "id_profil",referencedColumnName = "id_profil",nullable = false)
    @ManyToOne(cascade = CascadeType.ALL)
    Profil profil;

}

package com.itu.working.Dto;

import com.itu.working.model.Espace;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SituationEspace {
    Espace espace;
    List<CouleurHeure> couleurHeures;


}

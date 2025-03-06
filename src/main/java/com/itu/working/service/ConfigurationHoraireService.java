package com.itu.working.service;

import com.itu.working.model.ConfigurationHoraire;
import com.itu.working.repository.ConfigurationHoraireRepository;
import org.springframework.stereotype.Service;

@Service
public class ConfigurationHoraireService {
    private ConfigurationHoraireRepository configurationHoraireRepository;
    public ConfigurationHoraireService(ConfigurationHoraireRepository configurationHoraireRepository){
        this.configurationHoraireRepository=configurationHoraireRepository;

    }
    public ConfigurationHoraire getConfigurationHoraire(){
        return this.configurationHoraireRepository.findAll().get(0);
    }
}

package com.itu.working.service;

import com.itu.working.model.Espace;
import com.itu.working.repository.EspaceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EspaceService {
    EspaceRepository espaceRepository;
    public EspaceService(EspaceRepository espaceRepository){
        this.espaceRepository=espaceRepository;

    }
    public List<Espace> findAllOrderById(){
        return  espaceRepository.findAllByOrderByIdEspaceAsc();

    }
}

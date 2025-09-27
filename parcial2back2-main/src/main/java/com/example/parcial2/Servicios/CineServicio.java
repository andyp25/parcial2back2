package com.example.parcial2.Servicios;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CineServicio {

    private CineRepository cineRepository;

    public CineServicio(CineRepository cineRepository) {
        this.cineRepository = cineRepository;
    }

    @Transactional
    public Cine save(Cine cine) {
        return cineRepository.save(cine);
    }
}

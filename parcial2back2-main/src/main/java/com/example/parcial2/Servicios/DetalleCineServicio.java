package com.example.parcial2.Servicios;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DetalleCineServicio {

    private DetalleCineRepository detalleRepository;

    public DetalleCineServicio(DetalleCineRepository detalleRepository) {
        this.detalleRepository = detalleRepository;
    }

    @Transactional
    public DetalleCine save(DetalleCine detalle) {
        return detalleRepository.save(detalle);
    }
}


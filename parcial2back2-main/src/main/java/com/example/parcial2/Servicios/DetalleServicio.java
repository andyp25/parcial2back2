package com.example.parcial2.Servicios;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SalaServicio {

    private final SalaRepository salaRepository;
    private final CineRepository cineRepository;

    public SalaServicio(SalaRepository salaRepository, CineRepository cineRepository) {
        this.salaRepository = salaRepository;
        this.cineRepository = cineRepository;
    }

    @Transactional
    public Sala guardar(Sala sala) {
        return salaRepository.save(sala);
    }

    @Transactional
    public Sala guardarDto(SalaDTO dto) {
        if (dto == null) throw new IllegalArgumentException("SalaDTO no puede ser null");
        if (dto.getCineId() == null) throw new IllegalArgumentException("cineId es requerido en SalaDTO");

        Cine cine = cineRepository.findById(dto.getCineId())
                .orElseThrow(() -> new IllegalArgumentException("No existe Cine con id: " + dto.getCineId()));

        Sala sala = SalaMapper.toEntity(dto, cine);
        return salaRepository.save(sala);
    }
}


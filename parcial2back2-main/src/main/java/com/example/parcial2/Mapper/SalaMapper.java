package com.example.parcial2.Mapper;

public class SalaMapper {

    private SalaMapper() {}

    public static SalaDTO toDto(Sala sala) {
        if (sala == null) return null;
        Long cineId = (sala.getCine() != null) ? sala.getCine().getId() : null;
        return new SalaDTO(
                sala.getId(),
                sala.getNombre(),
                sala.getCapacidad(),
                sala.getTipo(),
                cineId
        );
    }


    public static Sala toEntity(SalaDTO dto) {
        if (dto == null) return null;
        Sala sala = new Sala();
        sala.setId(dto.getId());
        sala.setNombre(dto.getNombre());
        sala.setCapacidad(dto.getCapacidad());
        sala.setTipo(dto.getTipo());
        return sala;
    }


    public static Sala toEntity(SalaDTO dto, Cine cine) {
        Sala sala = toEntity(dto);
        sala.setCine(cine);
        return sala;
    }
}

package com.example.parcial2.DTO;

public class SalaDTO {

    private Integer id;
    private String nombre;
    private Integer capacidad;
    private String tipo;
    private Integer cineId;

    public SalaDTO() {}

    public SalaDTO(Integer id, String nombre, Integer capacidad, String tipo, Integer cineId) {
        this.id = id;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.cineId = cineId;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getCapacidad() { return capacidad; }
    public void setCapacidad(Integer capacidad) { this.capacidad = capacidad; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Long getCineId() { return cineId; }
    public void setCineId(Long cineId) { this.cineId = cineId; }

    @Override
    public String toString() {
        return "SalaDTO{id=" + id + ", nombre='" + nombre + "', capacidad=" + capacidad + ", tipo='" + tipo + "', cineId=" + cineId + "}";
    }
}

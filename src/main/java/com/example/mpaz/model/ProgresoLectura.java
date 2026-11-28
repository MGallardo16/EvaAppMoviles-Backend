package com.example.mpaz.model;

import jakarta.persistence.*;

@Entity
@Table(name = "progreso_lectura")
public class ProgresoLectura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer estudianteId;
    private Integer unidadId;
    private Boolean contenidoVisto = false;

    public ProgresoLectura() {}

    public ProgresoLectura(Integer estudianteId, Integer unidadId, Boolean contenidoVisto) {
        this.estudianteId = estudianteId;
        this.unidadId = unidadId;
        this.contenidoVisto = contenidoVisto;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getEstudianteId() { return estudianteId; }
    public void setEstudianteId(Integer estudianteId) { this.estudianteId = estudianteId; }
    public Integer getUnidadId() { return unidadId; }
    public void setUnidadId(Integer unidadId) { this.unidadId = unidadId; }
    public Boolean getContenidoVisto() { return contenidoVisto; }
    public void setContenidoVisto(Boolean contenidoVisto) { this.contenidoVisto = contenidoVisto; }
}
package com.example.mpaz.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "materiales_oa")
public class MaterialOA {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String titulo;

    // DOCUMENTO, VIDEO, ENLACE, PRESENTACION
    private String tipo;

    @Column(columnDefinition = "TEXT")
    private String url;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "objetivo_id_db")
    @JsonIgnore
    private ObjetivoAprendizaje objetivo;

    public MaterialOA() {}

    public MaterialOA(String titulo, String tipo, String url, String descripcion) {
        this.titulo = titulo;
        this.tipo = tipo;
        this.url = url;
        this.descripcion = descripcion;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public ObjetivoAprendizaje getObjetivo() { return objetivo; }
    public void setObjetivo(ObjetivoAprendizaje objetivo) { this.objetivo = objetivo; }
}

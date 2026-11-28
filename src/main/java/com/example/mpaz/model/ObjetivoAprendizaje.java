package com.example.mpaz.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "objetivos_aprendizaje")
public class ObjetivoAprendizaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDb;

    // Código visual como "OA 03" (mantiene compatibilidad con tu modelo Kotlin)
    private String id;
    private String codigoOficial;

    @Column(columnDefinition = "TEXT")
    private String descripcion;
    private String ejeCurricular;

    @ManyToOne
    @JoinColumn(name = "unidad_id")
    @JsonIgnore
    private UnidadDidactica unidad;

    public ObjetivoAprendizaje() {}

    public ObjetivoAprendizaje(String id, String codigoOficial, String descripcion, String ejeCurricular) {
        this.id = id;
        this.codigoOficial = codigoOficial;
        this.descripcion = descripcion;
        this.ejeCurricular = ejeCurricular;
    }

    public Integer getIdDb() { return idDb; }
    public void setIdDb(Integer idDb) { this.idDb = idDb; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCodigoOficial() { return codigoOficial; }
    public void setCodigoOficial(String codigoOficial) { this.codigoOficial = codigoOficial; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getEjeCurricular() { return ejeCurricular; }
    public void setEjeCurricular(String ejeCurricular) { this.ejeCurricular = ejeCurricular; }

    public UnidadDidactica getUnidad() { return unidad; }
    public void setUnidad(UnidadDidactica unidad) { this.unidad = unidad; }
}
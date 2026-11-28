package com.example.mpaz.model;

import jakarta.persistence.*;
import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "intentos_evaluacion")
public class IntentoEvaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer estudianteId;
    private Integer unidadId;
    private Integer numeroIntento;
    private Integer puntajeObtenido;
    private Integer puntajeTotal;
    private Integer porcentaje;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "respuestas_intento", joinColumns = @JoinColumn(name = "intento_id"))
    @MapKeyColumn(name = "pregunta_id")
    @Column(name = "opcion_seleccionada_index")
    private Map<Integer, Integer> respuestasSeleccionadas = new HashMap<>();

    public IntentoEvaluacion() {}

    public IntentoEvaluacion(Integer estudianteId, Integer unidadId, Integer numeroIntento, Integer puntajeObtenido, Integer puntajeTotal, Integer porcentaje, Map<Integer, Integer> respuestasSeleccionadas) {
        this.estudianteId = estudianteId;
        this.unidadId = unidadId;
        this.numeroIntento = numeroIntento;
        this.puntajeObtenido = puntajeObtenido;
        this.puntajeTotal = puntajeTotal;
        this.porcentaje = porcentaje;
        this.respuestasSeleccionadas = respuestasSeleccionadas;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getEstudianteId() { return estudianteId; }
    public void setEstudianteId(Integer estudianteId) { this.estudianteId = estudianteId; }
    public Integer getUnidadId() { return unidadId; }
    public void setUnidadId(Integer unidadId) { this.unidadId = unidadId; }
    public Integer getNumeroIntento() { return numeroIntento; }
    public void setNumeroIntento(Integer numeroIntento) { this.numeroIntento = numeroIntento; }
    public Integer getPuntajeObtenido() { return puntajeObtenido; }
    public void setPuntajeObtenido(Integer puntajeObtenido) { this.puntajeObtenido = puntajeObtenido; }
    public Integer getPuntajeTotal() { return puntajeTotal; }
    public void setPuntajeTotal(Integer puntajeTotal) { this.puntajeTotal = puntajeTotal; }
    public Integer getPorcentaje() { return porcentaje; }
    public void setPorcentaje(Integer porcentaje) { this.porcentaje = porcentaje; }
    public Map<Integer, Integer> getRespuestasSeleccionadas() { return respuestasSeleccionadas; }
    public void setRespuestasSeleccionadas(Map<Integer, Integer> respuestasSeleccionadas) { this.respuestasSeleccionadas = respuestasSeleccionadas; }
}

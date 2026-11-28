package com.example.mpaz.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "preguntas")
public class Pregunta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "TEXT")
    private String enunciado;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "opciones_pregunta", joinColumns = @JoinColumn(name = "pregunta_id"))
    @Column(name = "texto_opcion")
    private List<String> opciones = new ArrayList<>();

    private Integer respuestaCorrectaIndex;
    private String oaRelacionadoId;

    @ManyToOne
    @JoinColumn(name = "unidad_id")
    @JsonIgnore
    private UnidadDidactica unidad;

    public Pregunta() {}

    public Pregunta(String enunciado, List<String> opciones, Integer respuestaCorrectaIndex, String oaRelacionadoId) {
        this.enunciado = enunciado;
        this.opciones = opciones;
        this.respuestaCorrectaIndex = respuestaCorrectaIndex;
        this.oaRelacionadoId = oaRelacionadoId;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getEnunciado() { return enunciado; }
    public void setEnunciado(String enunciado) { this.enunciado = enunciado; }

    public List<String> getOpciones() { return opciones; }
    public void setOpciones(List<String> opciones) { this.opciones = opciones; }

    public Integer getRespuestaCorrectaIndex() { return respuestaCorrectaIndex; }
    public void setRespuestaCorrectaIndex(Integer respuestaCorrectaIndex) { this.respuestaCorrectaIndex = respuestaCorrectaIndex; }

    public String getOaRelacionadoId() { return oaRelacionadoId; }
    public void setOaRelacionadoId(String oaRelacionadoId) { this.oaRelacionadoId = oaRelacionadoId; }

    public UnidadDidactica getUnidad() { return unidad; }
    public void setUnidad(UnidadDidactica unidad) { this.unidad = unidad; }
}
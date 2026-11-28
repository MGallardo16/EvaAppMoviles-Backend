package com.example.mpaz.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "informes_pedagogicos")
public class InformePedagogico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer estudianteId;
    private String estudianteNombre;
    private String curso = "6.º Básico A";

    @Enumerated(EnumType.STRING)
    private Asignatura asignatura;

    private String unidadTitulo;
    private String oaCodigo;
    private Integer rendimientoPorcentaje;
    private Integer respuestasCorrectas;
    private Integer respuestasIncorrectas;

    @Column(columnDefinition = "TEXT")
    private String fortalezas;

    @Column(columnDefinition = "TEXT")
    private String contenidosAReforzar;

    private String fechaGeneracion = LocalDate.now().toString();
    private String estadoValidacion = "PENDIENTE DE VALIDACIÓN";

    public InformePedagogico() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getEstudianteId() { return estudianteId; }
    public void setEstudianteId(Integer estudianteId) { this.estudianteId = estudianteId; }
    public String getEstudianteNombre() { return estudianteNombre; }
    public void setEstudianteNombre(String estudianteNombre) { this.estudianteNombre = estudianteNombre; }
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
    public Asignatura getAsignatura() { return asignatura; }
    public void setAsignatura(Asignatura asignatura) { this.asignatura = asignatura; }
    public String getUnidadTitulo() { return unidadTitulo; }
    public void setUnidadTitulo(String unidadTitulo) { this.unidadTitulo = unidadTitulo; }
    public String getOaCodigo() { return oaCodigo; }
    public void setOaCodigo(String oaCodigo) { this.oaCodigo = oaCodigo; }
    public Integer getRendimientoPorcentaje() { return rendimientoPorcentaje; }
    public void setRendimientoPorcentaje(Integer rendimientoPorcentaje) { this.rendimientoPorcentaje = rendimientoPorcentaje; }
    public Integer getRespuestasCorrectas() { return respuestasCorrectas; }
    public void setRespuestasCorrectas(Integer respuestasCorrectas) { this.respuestasCorrectas = respuestasCorrectas; }
    public Integer getRespuestasIncorrectas() { return respuestasIncorrectas; }
    public void setRespuestasIncorrectas(Integer respuestasIncorrectas) { this.respuestasIncorrectas = respuestasIncorrectas; }
    public String getFortalezas() { return fortalezas; }
    public void setFortalezas(String fortalezas) { this.fortalezas = fortalezas; }
    public String getContenidosAReforzar() { return contenidosAReforzar; }
    public void setContenidosAReforzar(String contenidosAReforzar) { this.contenidosAReforzar = contenidosAReforzar; }
    public String getFechaGeneracion() { return fechaGeneracion; }
    public void setFechaGeneracion(String fechaGeneracion) { this.fechaGeneracion = fechaGeneracion; }
    public String getEstadoValidacion() { return estadoValidacion; }
    public void setEstadoValidacion(String estadoValidacion) { this.estadoValidacion = estadoValidacion; }
}
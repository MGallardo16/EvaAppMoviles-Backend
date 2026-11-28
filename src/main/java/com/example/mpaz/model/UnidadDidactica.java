package com.example.mpaz.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "unidades_didacticas")
public class UnidadDidactica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Asignatura asignatura;

    @Column(nullable = false)
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String explicacionContenido;

    @Enumerated(EnumType.STRING)
    private EstadoUnidad estado = EstadoUnidad.EN_REVISION;

    // Para cumplir con la función estilo Blackboard AVA (ocultar/mostrar contenido al estudiante)
    private Boolean visible = true;

    // Configurable por el Docente (1 a 5 intentos)
    private Integer maxIntentos = 2;

    @OneToMany(mappedBy = "unidad", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<ObjetivoAprendizaje> objetivos = new ArrayList<>();

    @OneToMany(mappedBy = "unidad", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Pregunta> preguntasPrueba = new ArrayList<>();

    public UnidadDidactica() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Asignatura getAsignatura() { return asignatura; }
    public void setAsignatura(Asignatura asignatura) { this.asignatura = asignatura; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getExplicacionContenido() { return explicacionContenido; }
    public void setExplicacionContenido(String explicacionContenido) { this.explicacionContenido = explicacionContenido; }

    public EstadoUnidad getEstado() { return estado; }
    public void setEstado(EstadoUnidad estado) { this.estado = estado; }

    public Boolean getVisible() { return visible; }
    public void setVisible(Boolean visible) { this.visible = visible; }

    public Integer getMaxIntentos() { return maxIntentos; }
    public void setMaxIntentos(Integer maxIntentos) { this.maxIntentos = maxIntentos; }

    public List<ObjetivoAprendizaje> getObjetivos() { return objetivos; }
    public void setObjetivos(List<ObjetivoAprendizaje> objetivos) {
        this.objetivos = objetivos;
        if (objetivos != null) {
            objetivos.forEach(o -> o.setUnidad(this));
        }
    }

    public List<Pregunta> getPreguntasPrueba() { return preguntasPrueba; }
    public void setPreguntasPrueba(List<Pregunta> preguntasPrueba) {
        this.preguntasPrueba = preguntasPrueba;
        if (preguntasPrueba != null) {
            preguntasPrueba.forEach(p -> p.setUnidad(this));
        }
    }
}

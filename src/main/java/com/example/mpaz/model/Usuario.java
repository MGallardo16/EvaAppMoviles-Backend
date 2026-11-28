package com.example.mpaz.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String rut;

    @Column(nullable = false)
    private String nombre;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) // Permite recibir password en JSON, pero nunca la devuelve
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RolUsuario rol;

    @Enumerated(EnumType.STRING)
    private Asignatura asignaturaDocente;

    public Usuario() {}

    public Usuario(String rut, String nombre, String password, RolUsuario rol, Asignatura asignaturaDocente) {
        this.rut = rut;
        this.nombre = nombre;
        this.password = password;
        this.rol = rol;
        this.asignaturaDocente = asignaturaDocente;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getRut() { return rut; }
    public void setRut(String rut) { this.rut = rut; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public RolUsuario getRol() { return rol; }
    public void setRol(RolUsuario rol) { this.rol = rol; }

    public Asignatura getAsignaturaDocente() { return asignaturaDocente; }
    public void setAsignaturaDocente(Asignatura asignaturaDocente) { this.asignaturaDocente = asignaturaDocente; }
}
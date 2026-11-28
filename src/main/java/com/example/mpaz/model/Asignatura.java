package com.example.mpaz.model;

public enum Asignatura {
    LENGUAJE("Lenguaje y Comunicación"),
    MATEMATICA("Matemática"),
    CIENCIAS("Ciencias Naturales"),
    HISTORIA("Historia, Geografía y C. Sociales");

    private final String nombreMostrar;

    Asignatura(String nombreMostrar) {
        this.nombreMostrar = nombreMostrar;
    }

    public String getNombreMostrar() {
        return nombreMostrar;
    }
}

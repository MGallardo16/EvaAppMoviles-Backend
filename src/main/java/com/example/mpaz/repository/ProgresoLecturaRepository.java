package com.example.mpaz.repository;

import com.example.mpaz.model.ProgresoLectura;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ProgresoLecturaRepository extends JpaRepository<ProgresoLectura, Integer> {
    Optional<ProgresoLectura> findByEstudianteIdAndUnidadId(Integer estudianteId, Integer unidadId);
}

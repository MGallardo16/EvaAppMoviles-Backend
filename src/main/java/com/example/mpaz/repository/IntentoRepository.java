package com.example.mpaz.repository;

import com.example.mpaz.model.IntentoEvaluacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IntentoRepository extends JpaRepository<IntentoEvaluacion, Integer> {
    List<IntentoEvaluacion> findByEstudianteIdAndUnidadIdOrderByNumeroIntentoAsc(Integer estudianteId, Integer unidadId);
}
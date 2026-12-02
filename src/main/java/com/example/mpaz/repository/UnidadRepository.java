package com.example.mpaz.repository;

import com.example.mpaz.model.Asignatura;
import com.example.mpaz.model.EstadoUnidad;
import com.example.mpaz.model.UnidadDidactica;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UnidadRepository extends JpaRepository<UnidadDidactica, Integer> {
    List<UnidadDidactica> findByAsignatura(Asignatura asignatura);
    List<UnidadDidactica> findByAsignaturaAndEstadoAndVisibleTrue(Asignatura asignatura, EstadoUnidad estado);
}

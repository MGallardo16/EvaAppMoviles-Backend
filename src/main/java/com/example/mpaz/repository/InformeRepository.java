package com.example.mpaz.repository;

import com.example.mpaz.model.Asignatura;
import com.example.mpaz.model.InformePedagogico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InformeRepository extends JpaRepository<InformePedagogico, Integer> {
    List<InformePedagogico> findByAsignatura(Asignatura asignatura);
}

package com.example.mpaz.controller;

import com.example.mpaz.model.Asignatura;
import com.example.mpaz.model.EstadoUnidad;
import com.example.mpaz.model.UnidadDidactica;
import com.example.mpaz.repository.UnidadRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/unidades")
public class UnidadController {

    private final UnidadRepository unidadRepo;

    public UnidadController(UnidadRepository unidadRepo) {
        this.unidadRepo = unidadRepo;
    }

    // UTP: Listar todas las unidades de todas las asignaturas
    @GetMapping
    public List<UnidadDidactica> listarTodas() {
        return unidadRepo.findAll();
    }

    // Docente: Listar todas las unidades de su asignatura (incluyendo las ocultas)
    @GetMapping("/docente/{asignatura}")
    public List<UnidadDidactica> listarParaDocente(@PathVariable Asignatura asignatura) {
        return unidadRepo.findByAsignatura(asignatura);
    }

    // Estudiante: Listar solo las unidades visibles de la asignatura seleccionada
    @GetMapping("/estudiante/{asignatura}")
    public List<UnidadDidactica> listarParaEstudiante(@PathVariable Asignatura asignatura) {
        return unidadRepo.findByAsignaturaAndVisibleTrue(asignatura);
    }

    // Docente / Postman: Crear nueva unidad didáctica con sus OA y preguntas
    @PostMapping
    public ResponseEntity<UnidadDidactica> crearUnidad(@RequestBody UnidadDidactica unidad) {
        // Aseguramos los vínculos bidireccionales JPA antes de guardar
        if (unidad.getObjetivos() != null) {
            unidad.getObjetivos().forEach(o -> o.setUnidad(unidad));
        }
        if (unidad.getPreguntasPrueba() != null) {
            unidad.getPreguntasPrueba().forEach(p -> p.setUnidad(unidad));
        }
        if (unidad.getEstado() == null) {
            unidad.setEstado(EstadoUnidad.EN_REVISION);
        }
        if (unidad.getVisible() == null) {
            unidad.setVisible(true);
        }
        if (unidad.getMaxIntentos() == null) {
            unidad.setMaxIntentos(2);
        }
        return ResponseEntity.ok(unidadRepo.save(unidad));
    }

    // UTP: Autorizar o devolver a revisión una unidad
    @PatchMapping("/{id}/estado")
    public ResponseEntity<UnidadDidactica> cambiarEstado(@PathVariable Integer id, @RequestParam EstadoUnidad estado) {
        return unidadRepo.findById(id).map(u -> {
            u.setEstado(estado);
            return ResponseEntity.ok(unidadRepo.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Docente: Ocultar o mostrar unidad (Estilo Blackboard AVA)
    @PatchMapping("/{id}/visibilidad")
    public ResponseEntity<UnidadDidactica> cambiarVisibilidad(@PathVariable Integer id, @RequestParam Boolean visible) {
        return unidadRepo.findById(id).map(u -> {
            u.setVisible(visible);
            return ResponseEntity.ok(unidadRepo.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Docente: Definir límite de intentos (1 a 5)
    @PatchMapping("/{id}/intentos")
    public ResponseEntity<UnidadDidactica> actualizarIntentos(@PathVariable Integer id, @RequestParam Integer limite) {
        if (limite < 1 || limite > 5) {
            return ResponseEntity.badRequest().build();
        }
        return unidadRepo.findById(id).map(u -> {
            u.setMaxIntentos(limite);
            return ResponseEntity.ok(unidadRepo.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }
}

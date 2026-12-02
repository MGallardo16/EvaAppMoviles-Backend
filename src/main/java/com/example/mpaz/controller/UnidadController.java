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

    @GetMapping
    public List<UnidadDidactica> listarTodas() {
        return unidadRepo.findAll();
    }

    @GetMapping("/docente/{asignatura}")
    public List<UnidadDidactica> listarParaDocente(@PathVariable Asignatura asignatura) {
        return unidadRepo.findByAsignatura(asignatura);
    }

    @GetMapping("/estudiante/{asignatura}")
    public List<UnidadDidactica> listarParaEstudiante(@PathVariable Asignatura asignatura) {
        return unidadRepo.findByAsignaturaAndEstadoAndVisibleTrue(asignatura, EstadoUnidad.APROBADA);
    }

    @PostMapping
    public ResponseEntity<UnidadDidactica> crearUnidad(@RequestBody UnidadDidactica unidad) {
        if (unidad.getObjetivos() != null) {
            unidad.getObjetivos().forEach(o -> o.setUnidad(unidad));
        }
        if (unidad.getPreguntasPrueba() != null) {
            unidad.getPreguntasPrueba().forEach(p -> p.setUnidad(unidad));
        }
        unidad.setEstado(EstadoUnidad.EN_REVISION);
        unidad.setVisible(false);
        unidad.setMotivoRechazo(null);

        if (unidad.getMaxIntentos() == null) {
            unidad.setMaxIntentos(2);
        }
        return ResponseEntity.ok(unidadRepo.save(unidad));
    }

    @PostMapping("/utp")
    public ResponseEntity<UnidadDidactica> crearUnidadPorUtp(@RequestBody UnidadDidactica unidad) {
        if (unidad.getObjetivos() != null) {
            unidad.getObjetivos().forEach(o -> o.setUnidad(unidad));
        }
        if (unidad.getPreguntasPrueba() != null) {
            unidad.getPreguntasPrueba().forEach(p -> p.setUnidad(unidad));
        }
        unidad.setEstado(EstadoUnidad.APROBADA);
        unidad.setVisible(false);
        unidad.setMotivoRechazo(null);

        if (unidad.getMaxIntentos() == null) {
            unidad.setMaxIntentos(2);
        }
        return ResponseEntity.ok(unidadRepo.save(unidad));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<UnidadDidactica> cambiarEstado(
            @PathVariable Integer id,
            @RequestParam EstadoUnidad estado,
            @RequestParam(required = false) String motivo) {
        return unidadRepo.findById(id).map(u -> {
            u.setEstado(estado);
            if (estado == EstadoUnidad.RECHAZADA) {
                u.setMotivoRechazo(motivo);
            } else {
                u.setMotivoRechazo(null);
            }
            return ResponseEntity.ok(unidadRepo.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/visibilidad")
    public ResponseEntity<UnidadDidactica> cambiarVisibilidad(@PathVariable Integer id, @RequestParam Boolean visible) {
        return unidadRepo.findById(id).map(u -> {
            if (Boolean.TRUE.equals(visible) && u.getEstado() != EstadoUnidad.APROBADA) {
                return ResponseEntity.badRequest().<UnidadDidactica>build();
            }
            u.setVisible(visible);
            return ResponseEntity.ok(unidadRepo.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }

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

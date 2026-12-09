package com.example.mpaz.controller;

import com.example.mpaz.model.Asignatura;
import com.example.mpaz.model.InformePedagogico;
import com.example.mpaz.model.RolUsuario;
import com.example.mpaz.model.Usuario;
import com.example.mpaz.repository.InformeRepository;
import com.example.mpaz.repository.UsuarioRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/informes")
public class InformeController {

    private final InformeRepository informeRepo;
    private final UsuarioRepository usuarioRepo;

    public InformeController(InformeRepository informeRepo, UsuarioRepository usuarioRepo) {
        this.informeRepo = informeRepo;
        this.usuarioRepo = usuarioRepo;
    }

    public record GenerarInformeRequest(
            Integer estudianteId,
            String estudianteNombre,
            Asignatura asignatura,
            String unidadTitulo,
            String oaCodigo,
            Integer rendimientoPorcentaje
    ) {}

    @GetMapping("/estudiantes")
    public List<Usuario> listarEstudiantesDisponibles() {
        return usuarioRepo.findByRol(RolUsuario.ESTUDIANTE);
    }

    @GetMapping("/asignatura/{asignatura}")
    public List<InformePedagogico> listarPorAsignatura(@PathVariable Asignatura asignatura) {
        return informeRepo.findByAsignatura(asignatura);
    }

    @PostMapping("/generar")
    public ResponseEntity<InformePedagogico> generarInforme(@RequestBody GenerarInformeRequest req) {
        int logro = req.rendimientoPorcentaje() != null ? Math.max(0, Math.min(100, req.rendimientoPorcentaje())) : 75;
        int totalPreguntas = 10;
        int correctas = Math.round((logro / 100f) * totalPreguntas);
        int incorrectas = totalPreguntas - correctas;

        String fortalezas;
        String aReforzar;

        if (logro >= 80) {
            fortalezas = "Dominio destacado de los conceptos clave de " + req.unidadTitulo() + " y aplicación autónoma del " + req.oaCodigo() + ".";
            aReforzar = "Profundizar en análisis crítico y transferencia de aprendizajes a contextos complejos.";
        } else if (logro >= 60) {
            fortalezas = "Comprensión adecuada de las ideas principales trabajadas en " + req.unidadTitulo() + ".";
            aReforzar = "Reforzar la resolución de ejercicios de desarrollo y síntesis asociados al " + req.oaCodigo() + ".";
        } else {
            fortalezas = "Participación en las actividades iniciales y reconocimiento de vocabulario básico de la unidad.";
            aReforzar = "Requiere acompañamiento guiado y repaso integral de los contenidos fundamentales del " + req.oaCodigo() + ".";
        }

        InformePedagogico inf = new InformePedagogico();
        inf.setEstudianteId(req.estudianteId());
        inf.setEstudianteNombre(req.estudianteNombre());
        inf.setCurso("6.º Básico A");
        inf.setAsignatura(req.asignatura());
        inf.setUnidadTitulo(req.unidadTitulo());
        inf.setOaCodigo(req.oaCodigo());
        inf.setRendimientoPorcentaje(logro);
        inf.setRespuestasCorrectas(correctas);
        inf.setRespuestasIncorrectas(incorrectas);
        inf.setFortalezas(fortalezas);
        inf.setContenidosAReforzar(aReforzar);
        inf.setFechaGeneracion(LocalDate.now().toString());
        inf.setEstadoValidacion("PENDIENTE DE VALIDACIÓN");

        return ResponseEntity.ok(informeRepo.saveAndFlush(inf));
    }

    @PatchMapping("/{id}/validar")
    public ResponseEntity<InformePedagogico> validarInforme(@PathVariable Integer id) {
        return informeRepo.findById(id).map(inf -> {
            inf.setEstadoValidacion("VALIDADO POR DOCENTE");
            return ResponseEntity.ok(informeRepo.save(inf));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarInforme(@PathVariable Integer id) {
        if (!informeRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        informeRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/descargar")
    public ResponseEntity<byte[]> descargarInforme(@PathVariable Integer id) {
        return informeRepo.findById(id).map(inf -> {
            String contenido = """
                    ========================================================
                    INFORME PEDAGÓGICO INDIVIDUAL - PLATAFORMA MPAZ 6.º
                    ========================================================
                    Fecha de Emisión : %s
                    Estado           : %s
                    --------------------------------------------------------
                    Estudiante       : %s
                    Curso            : %s
                    Asignatura       : %s
                    Unidad Evaluada  : %s
                    Objetivo (OA)    : %s
                    --------------------------------------------------------
                    RESULTADOS DE EVALUACIÓN:
                    - Porcentaje de Logro  : %d%%
                    - Respuestas Correctas : %d
                    - Respuestas Incorrectas: %d
                    
                    FORTALEZAS DETECTADAS:
                    %s
                    
                    CONTENIDOS A REFORZAR:
                    %s
                    ========================================================
                    """.formatted(
                    inf.getFechaGeneracion(),
                    inf.getEstadoValidacion(),
                    inf.getEstudianteNombre(),
                    inf.getCurso(),
                    inf.getAsignatura().getNombreMostrar(),
                    inf.getUnidadTitulo(),
                    inf.getOaCodigo(),
                    inf.getRendimientoPorcentaje(),
                    inf.getRespuestasCorrectas(),
                    inf.getRespuestasIncorrectas(),
                    inf.getFortalezas(),
                    inf.getContenidosAReforzar()
            );

            byte[] bytes = contenido.getBytes(StandardCharsets.UTF_8);
            String filename = "Informe_" + inf.getAsignatura().name() + "_" + inf.getId() + ".txt";

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                    .contentType(MediaType.TEXT_PLAIN)
                    .body(bytes);
        }).orElse(ResponseEntity.notFound().build());
    }
}
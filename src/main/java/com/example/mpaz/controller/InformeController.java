package com.example.mpaz.controller;

import com.example.mpaz.model.Asignatura;
import com.example.mpaz.model.InformePedagogico;
import com.example.mpaz.repository.InformeRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api/informes")
public class InformeController {

    private final InformeRepository informeRepo;

    public InformeController(InformeRepository informeRepo) {
        this.informeRepo = informeRepo;
    }

    // Docente: Consultar informes por asignatura
    @GetMapping("/asignatura/{asignatura}")
    public List<InformePedagogico> listarPorAsignatura(@PathVariable Asignatura asignatura) {
        return informeRepo.findByAsignatura(asignatura);
    }

    // Docente: Validar informe pedagógico
    @PatchMapping("/{id}/validar")
    public ResponseEntity<InformePedagogico> validarInforme(@PathVariable Integer id) {
        return informeRepo.findById(id).map(inf -> {
            inf.setEstadoValidacion("VALIDADO POR DOCENTE");
            return ResponseEntity.ok(informeRepo.save(inf));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Docente: Descargar informe pedagógico como archivo de reporte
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
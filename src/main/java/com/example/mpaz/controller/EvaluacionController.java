package com.example.mpaz.controller;

import com.example.mpaz.model.*;
import com.example.mpaz.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/api/evaluaciones")
public class EvaluacionController {

    private final UnidadRepository unidadRepo;
    private final IntentoRepository intentoRepo;
    private final ProgresoLecturaRepository progresoRepo;
    private final InformeRepository informeRepo;
    private final UsuarioRepository usuarioRepo;

    public EvaluacionController(UnidadRepository unidadRepo, IntentoRepository intentoRepo, ProgresoLecturaRepository progresoRepo, InformeRepository informeRepo, UsuarioRepository usuarioRepo) {
        this.unidadRepo = unidadRepo;
        this.intentoRepo = intentoRepo;
        this.progresoRepo = progresoRepo;
        this.informeRepo = informeRepo;
        this.usuarioRepo = usuarioRepo;
    }

    // Estudiante: Registrar audio/lectura vista (+40% avance)
    @PostMapping("/lectura")
    public ResponseEntity<?> marcarContenidoVisto(@RequestParam Integer estudianteId, @RequestParam Integer unidadId) {
        ProgresoLectura progreso = progresoRepo.findByEstudianteIdAndUnidadId(estudianteId, unidadId)
                .orElse(new ProgresoLectura(estudianteId, unidadId, false));
        progreso.setContenidoVisto(true);
        progresoRepo.save(progreso);
        return ResponseEntity.ok(Map.of("mensaje", "Progreso de lectura registrado"));
    }

    // Estudiante: Obtener avance e historial de intentos de una unidad
    @GetMapping("/avance")
    public ResponseEntity<?> obtenerAvance(@RequestParam Integer estudianteId, @RequestParam Integer unidadId) {
        boolean visto = progresoRepo.findByEstudianteIdAndUnidadId(estudianteId, unidadId)
                .map(ProgresoLectura::getContenidoVisto).orElse(false);
        List<IntentoEvaluacion> intentos = intentoRepo.findByEstudianteIdAndUnidadIdOrderByNumeroIntentoAsc(estudianteId, unidadId);

        int puntosLectura = visto ? 40 : 0;
        int mejorPorcentaje = intentos.stream().mapToInt(IntentoEvaluacion::getPorcentaje).max().orElse(0);
        int avanceTotal = puntosLectura + (int) ((mejorPorcentaje / 100.0) * 60);

        return ResponseEntity.ok(Map.of(
                "avanceTotal", avanceTotal,
                "contenidoVisto", visto,
                "intentos", intentos
        ));
    }

    // Estudiante: Enviar respuestas de prueba y generar Informe Pedagógico
    @PostMapping("/enviar")
    public ResponseEntity<?> enviarEvaluacion(
            @RequestParam Integer estudianteId,
            @RequestParam Integer unidadId,
            @RequestBody Map<Integer, Integer> respuestas) {

        UnidadDidactica unidad = unidadRepo.findById(unidadId).orElseThrow();
        List<IntentoEvaluacion> previos = intentoRepo.findByEstudianteIdAndUnidadIdOrderByNumeroIntentoAsc(estudianteId, unidadId);

        if (previos.size() >= unidad.getMaxIntentos()) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "Has alcanzado el límite máximo de intentos."));
        }

        int correctas = 0;
        int total = unidad.getPreguntasPrueba().size();
        for (Pregunta p : unidad.getPreguntasPrueba()) {
            if (Objects.equals(respuestas.get(p.getId()), p.getRespuestaCorrectaIndex())) {
                correctas++;
            }
        }
        int porcentaje = total > 0 ? (correctas * 100) / total : 0;

        IntentoEvaluacion nuevoIntento = new IntentoEvaluacion(
                estudianteId, unidadId, previos.size() + 1, correctas, total, porcentaje, respuestas
        );
        intentoRepo.save(nuevoIntento);

        // Generar informe pedagógico para el docente de esa asignatura
        Usuario estudiante = usuarioRepo.findById(estudianteId).orElseThrow();
        String oaCod = unidad.getObjetivos().isEmpty() ? "N/A" : unidad.getObjetivos().get(0).getId();

        InformePedagogico informe = new InformePedagogico();
        informe.setEstudianteId(estudianteId);
        informe.setEstudianteNombre(estudiante.getNombre());
        informe.setAsignatura(unidad.getAsignatura());
        informe.setUnidadTitulo(unidad.getTitulo());
        informe.setOaCodigo(oaCod);
        informe.setRendimientoPorcentaje(porcentaje);
        informe.setRespuestasCorrectas(correctas);
        informe.setRespuestasIncorrectas(total - correctas);
        informe.setFortalezas(porcentaje >= 60 ? "Logro satisfactorio de los objetivos evaluados." : "Identifica conceptos base de la unidad.");
        informe.setContenidosAReforzar(porcentaje < 60 ? "Reforzar contenidos de " + unidad.getTitulo() : "Ninguno crítico por el momento.");
        informeRepo.save(informe);

        return ResponseEntity.ok(nuevoIntento);
    }
}
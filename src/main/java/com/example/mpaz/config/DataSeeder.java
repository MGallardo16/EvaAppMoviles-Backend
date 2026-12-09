package com.example.mpaz.config;

import com.example.mpaz.model.*;
import com.example.mpaz.repository.InformeRepository;
import com.example.mpaz.repository.UnidadRepository;
import com.example.mpaz.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepo;
    private final UnidadRepository unidadRepo;
    private final InformeRepository informeRepo;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UsuarioRepository usuarioRepo, UnidadRepository unidadRepo, InformeRepository informeRepo, PasswordEncoder passwordEncoder) {
        this.usuarioRepo = usuarioRepo;
        this.unidadRepo = unidadRepo;
        this.informeRepo = informeRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        String pass = passwordEncoder.encode("1234");

        // Estudiantes (5 en total)
        crearUsuarioSiNoExiste("11111111-1", "Estudiante de Prueba (José Manuel Ignacio Dominíco Hernández Saviola)", pass, RolUsuario.ESTUDIANTE, null);
        crearUsuarioSiNoExiste("11111111-2", "Nancy Contreras", pass, RolUsuario.ESTUDIANTE, null);
        crearUsuarioSiNoExiste("11111111-3", "Rodrigo Escobar", pass, RolUsuario.ESTUDIANTE, null);
        crearUsuarioSiNoExiste("11111111-4", "Lautaro Paz", pass, RolUsuario.ESTUDIANTE, null);
        crearUsuarioSiNoExiste("11111111-5", "Valentín Fuentes", pass, RolUsuario.ESTUDIANTE, null);

        // UTP y Docentes
        crearUsuarioSiNoExiste("33333333-3", "Jefatura UTP", pass, RolUsuario.UTP, null);
        crearUsuarioSiNoExiste("22222222-2", "Prof. Lenguaje (María)", pass, RolUsuario.DOCENTE, Asignatura.LENGUAJE);
        crearUsuarioSiNoExiste("44444444-4", "Prof. Matemática (Carlos)", pass, RolUsuario.DOCENTE, Asignatura.MATEMATICA);
        crearUsuarioSiNoExiste("55555555-5", "Prof. Ciencias (Ana)", pass, RolUsuario.DOCENTE, Asignatura.CIENCIAS);
        crearUsuarioSiNoExiste("66666666-6", "Prof. Historia (Pedro)", pass, RolUsuario.DOCENTE, Asignatura.HISTORIA);

        if (unidadRepo.count() == 0) {
            // 1. Lenguaje
            UnidadDidactica u1 = new UnidadDidactica();
            u1.setAsignatura(Asignatura.LENGUAJE);
            u1.setTitulo("Unidad 1: Comprensión y Análisis de Textos");
            u1.setExplicacionContenido("Lectura analítica e interpretación de textos narrativos y argumentativos para Sexto Básico.");
            u1.setObjetivos(List.of(new ObjetivoAprendizaje("OA 03", "LENG-OA03", "Analizar aspectos relevantes de narraciones leídas para profundizar su comprensión.", "Lectura")));
            u1.setPreguntasPrueba(List.of(new Pregunta("¿Cuál es la idea principal del texto leído?", List.of("El viaje del héroe", "La descripción del paisaje", "Un diálogo entre personajes", "La conclusión del autor"), 0, "OA 03")));
            u1.setEstado(EstadoUnidad.APROBADA);
            u1.setVisible(true);
            unidadRepo.save(u1);

            // 2. Matemática
            UnidadDidactica u2 = new UnidadDidactica();
            u2.setAsignatura(Asignatura.MATEMATICA);
            u2.setTitulo("Unidad 1: Razonamiento y Problemas con Fracciones");
            u2.setExplicacionContenido("Resolución de problemas de la vida cotidiana aplicando suma y resta de fracciones.");
            u2.setObjetivos(List.of(new ObjetivoAprendizaje("OA 08", "MAT-OA08", "Resolver problemas que involucren fracciones propias e impropias.", "Números y Operaciones")));
            u2.setPreguntasPrueba(List.of(new Pregunta("Si Juan come 1/4 de pizza y María 2/4, ¿cuánto comieron en total?", List.of("1/2", "3/4", "2/8", "4/4"), 1, "OA 08")));
            u2.setEstado(EstadoUnidad.APROBADA);
            u2.setVisible(true);
            unidadRepo.save(u2);

            // 3. Ciencias
            UnidadDidactica u3 = new UnidadDidactica();
            u3.setAsignatura(Asignatura.CIENCIAS);
            u3.setTitulo("Unidad 1: Sistemas del Cuerpo Humano");
            u3.setExplicacionContenido("Investigación y análisis de los sistemas digestivo, circulatorio y respiratorio.");
            u3.setObjetivos(List.of(new ObjetivoAprendizaje("OA 05", "CN-OA05", "Explicar la función de los principales órganos del cuerpo humano.", "Cuerpo Humano y Salud")));
            u3.setPreguntasPrueba(List.of(new Pregunta("¿Qué órgano es responsable de bombear la sangre a todo el cuerpo?", List.of("Pulmones", "Estómago", "Corazón", "Cerebro"), 2, "OA 05")));
            unidadRepo.save(u3);

            // 4. Historia
            UnidadDidactica u4 = new UnidadDidactica();
            u4.setAsignatura(Asignatura.HISTORIA);
            u4.setTitulo("Unidad 1: Organización Democrática y Ciudadanía");
            u4.setExplicacionContenido("Comprender los derechos, deberes y el funcionamiento de la democracia en Chile.");
            u4.setObjetivos(List.of(new ObjetivoAprendizaje("OA 15", "HIST-OA15", "Explicar los aspectos fundamentales de la organización democrática de Chile.", "Formación Ciudadana")));
            u4.setPreguntasPrueba(List.of(new Pregunta("¿Cuál es el poder del Estado encargado de elaborar las leyes?", List.of("Poder Ejecutivo", "Poder Legislativo", "Poder Judicial", "Junta de Vecinos"), 1, "OA 15")));
            unidadRepo.save(u4);
        }

        if (informeRepo.count() == 0) {
            crearInformeDemo("Nancy Contreras", Asignatura.LENGUAJE, "Unidad 1: Comprensión de Textos", "OA 03 (Lectura)", 80, 4, 1, "Excelente comprensión global de la idea principal.", "Reforzar deducción de vocabulario.");
            crearInformeDemo("Rodrigo Escobar", Asignatura.MATEMATICA, "Unidad 1: Problemas con Fracciones", "OA 08 (Números)", 40, 2, 3, "Identifica fracciones simples con apoyo gráfico.", "Suma de fracciones con distinto denominador.");
            crearInformeDemo("Lautaro Paz", Asignatura.CIENCIAS, "Unidad 1: Sistemas del Cuerpo Humano", "OA 05 (Salud)", 90, 5, 0, "Distingue claramente las funciones de los órganos.", "Ninguno por el momento.");
            crearInformeDemo("Valentín Fuentes", Asignatura.HISTORIA, "Unidad 1: Democracia y Ciudadanía", "OA 15 (Ciudadanía)", 60, 3, 2, "Reconoce los poderes del Estado.", "Profundizar en deberes y derechos de la ciudadanía.");
        }

        System.out.println(">>> Datos iniciales de MPAZ verificados y cargados correctamente.");
    }

    private void crearUsuarioSiNoExiste(String rut, String nombre, String passwordEncriptada, RolUsuario rol, Asignatura asignatura) {
        if (usuarioRepo.findByRut(rut).isEmpty()) {
            usuarioRepo.save(new Usuario(rut, nombre, passwordEncriptada, rol, asignatura));
        }
    }

    private void crearInformeDemo(String nombre, Asignatura asig, String unidad, String oa, int porc, int corr, int incorr, String fort, String ref) {
        InformePedagogico inf = new InformePedagogico();
        inf.setEstudianteId(1);
        inf.setEstudianteNombre(nombre);
        inf.setAsignatura(asig);
        inf.setUnidadTitulo(unidad);
        inf.setOaCodigo(oa);
        inf.setRendimientoPorcentaje(porc);
        inf.setRespuestasCorrectas(corr);
        inf.setRespuestasIncorrectas(incorr);
        inf.setFortalezas(fort);
        inf.setContenidosAReforzar(ref);
        informeRepo.save(inf);
    }
}
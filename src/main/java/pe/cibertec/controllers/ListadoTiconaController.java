package pe.cibertec.controllers;

import org.springframework.web.bind.annotation.*;
import pe.cibertec.entities.Curso;
import pe.cibertec.service.AlumnoService;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class ListadoTiconaController {

    private final AlumnoService alumnoService;

    public ListadoTiconaController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }

    // Pregunta 03: Listar cursos con filtro opcional por parámetro
    @GetMapping
    public List<Curso> listar(@RequestParam(value = "filtro", required = false) String filtro) {
        if (filtro != null && !filtro.trim().isEmpty()) {
            return alumnoService.listarCursosConFiltro(filtro);
        }
        return alumnoService.listarTodosLosCursos();
    }
}
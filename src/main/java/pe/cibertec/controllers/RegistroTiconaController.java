package pe.cibertec.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.cibertec.entities.Alumno;
import pe.cibertec.service.AlumnoService;

@RestController
@RequestMapping("/api/alumnos")
public class RegistroTiconaController {

    private final AlumnoService alumnoService;

    public RegistroTiconaController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }

    // Pregunta 02: Registrar con mensajes de respuesta (200 OK)
    @PostMapping("/registrar")
    public ResponseEntity<?> registrar(@RequestBody Alumno alumno) {
        try {
            Alumno nuevoAlumno = alumnoService.registrarAlumno(alumno);
            return ResponseEntity.ok(nuevoAlumno);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al registrar alumno: " + e.getMessage());
        }
    }
}
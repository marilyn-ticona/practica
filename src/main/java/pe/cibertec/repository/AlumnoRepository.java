package pe.cibertec.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.cibertec.entities.Alumno;

public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
}

package pe.cibertec.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.cibertec.entities.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}
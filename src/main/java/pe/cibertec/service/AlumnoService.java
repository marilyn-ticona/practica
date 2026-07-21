package pe.cibertec.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import pe.cibertec.entities.Alumno;
import pe.cibertec.entities.Curso;
import pe.cibertec.repository.AlumnoRepository;

import java.util.List;

@Service
public class AlumnoService {

    private final AlumnoRepository alumnoRepository;

    @PersistenceContext
    private EntityManager em;

    public AlumnoService(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    // Registro individual con flush manual (tal cual el estilo de tu profe)
    @Transactional
    public Alumno registrarAlumno(Alumno alumno) {
        em.persist(alumno);
        em.flush(); // Sincroniza inmediatamente los cambios con la BD
        return alumno;
    }

    // Por si necesitas inserción por lotes para varios alumnos
    @Transactional
    public void registrarLote(List<Alumno> alumnos) {
        int i = 0;
        for (Alumno a : alumnos) {
            em.persist(a);
            i++;
            if (i % 10 == 0) { // Cada 10 inserciones
                em.flush();
                em.clear();
            }
        }
    }

    // Listado con JPQL y Fetch Size optimizado (estilo del profe)
    public List<Curso> listarCursosConFiltro(String filtro) {
        String jpql = "SELECT DISTINCT c FROM Curso c LEFT JOIN FETCH c.listaAlumnos " +
                "WHERE LOWER(c.nomCurso) LIKE LOWER(:filtro) OR LOWER(c.carrera) LIKE LOWER(:filtro)";

        return em.createQuery(jpql, Curso.class)
                .setParameter("filtro", "%" + filtro + "%")
                .setHint("org.hibernate.fetchSize", 5) // Lee de 5 en 5 para optimizar
                .getResultList();
    }

    public List<Curso> listarTodosLosCursos() {
        return em.createQuery("SELECT DISTINCT c FROM Curso c LEFT JOIN FETCH c.listaAlumnos", Curso.class)
                .setHint("org.hibernate.fetchSize", 5)
                .getResultList();
    }
}
package pe.cibertec.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "curso")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_curso")
    private Long codCurso;

    @Column(name = "nom_curso")
    private String nomCurso;

    private String carrera;

    @OneToMany(mappedBy = "curso", fetch = FetchType.LAZY)
    private List<Alumno> listaAlumnos;
}
package pe.cibertec.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "alumno")
@PrimaryKeyJoinColumn(name = "codigo")
public class Alumno extends Persona {

    // AQUÍ AGREGAMOS CASCADE = CASCADETYPE.ALL
    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "cod_curso")
    @JsonIgnoreProperties("listaAlumnos")
    private Curso curso;

    private String ciclo;
}
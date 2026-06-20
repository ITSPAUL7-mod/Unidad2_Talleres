package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Alumno;

public interface AlumnoRepository {

    public void crearAlumno(Alumno alumno);
    public Alumno consultarAlumnoPorId(String id);
}

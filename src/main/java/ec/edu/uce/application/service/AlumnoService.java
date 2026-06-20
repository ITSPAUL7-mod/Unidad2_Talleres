package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.infrastructure.repository.AlumnoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AlumnoService {

    @Inject
    private AlumnoRepositoryImpl ai;

    public void crearAlumno(Alumno alumno){

        this.ai.crearAlumno(alumno);

    }

    public Alumno consultarPorId(String id){
        return this.ai.consultarAlumnoPorId(id);
    }

}

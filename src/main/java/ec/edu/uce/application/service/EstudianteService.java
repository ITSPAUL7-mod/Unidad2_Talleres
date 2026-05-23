package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

//Aqui programamos toda la logica de negocio 
@ApplicationScoped
public class EstudianteService {

    @Inject
    private EstudianteRepository estudianteRepository;

    public void guardar(Estudiante estudiante){

        this.estudianteRepository.crear(estudiante);

    }

    public void eliminar(Integer id){

        this.estudianteRepository.eliminar(id);;

    }

    public Estudiante buscarPorId(Integer id){

        return this.estudianteRepository.seleccionar(id);

    }

    
    public void actualizar(Estudiante estudiante){

        this.estudianteRepository.actualizar(estudiante);

    }

    public List<Estudiante> consultarEstudiantes() {
        return estudianteRepository.seleccionarEstudiantes();
    }

    public List<Estudiante> consultarPorNombre(String nombre) {
        return estudianteRepository.seleccionarPorNombre(nombre);
    }

    public Estudiante consultarPorCedula(String cedula) {
        return this.estudianteRepository.seleccionarPorCedula(cedula);
    }


}

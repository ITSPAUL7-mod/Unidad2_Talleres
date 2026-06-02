package ec.edu.uce.application.service;

import java.time.LocalDate;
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

    public void guardar(Estudiante estudiante) {

        this.estudianteRepository.crear(estudiante);

    }

    public void eliminar(Integer id) {

        this.estudianteRepository.eliminar(id);
        ;

    }

    public Estudiante buscarPorId(Integer id) {

        return this.estudianteRepository.seleccionar(id);

    }

    public void actualizar(Estudiante estudiante) {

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

    public List<Estudiante> consultarPorGenero(String genero) {
        return estudianteRepository.seleccionarPorGenero(genero);

    }

    public List<Estudiante> consultarPorGeneroTyped(String genero) {
        return estudianteRepository.seleccionarPorGeneroTyped(genero);

    }

    public List<Estudiante> consultarPorFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        return estudianteRepository.seleccionarPorRangoFechas(fechaInicio, fechaFin);

    }

    public Long consultarContador() {
        return estudianteRepository.seleccionarContar();
    }

    public List<Estudiante> consultarTodosNative() {

        return estudianteRepository.seleccionarTodosNative();

    }

    public List<Estudiante> consultarEstudiantesCriteria() {
        return estudianteRepository.seleccionarEstudiantesCriteria();
    }

    public List<Estudiante> consultarPorNombreCriteria(String nombre) {
        return estudianteRepository.seleccionarPorNombreCriteria(nombre);
    }

    public List<Estudiante> consultarDinamicaCriteria(String nombre, String apellido) {
        return estudianteRepository.seleccionarDinamicoCriteria(nombre, apellido);
    }

}

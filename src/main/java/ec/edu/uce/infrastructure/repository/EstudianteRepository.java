package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Estudiante;

public interface EstudianteRepository {


    public void crear(Estudiante estudiante);
    public Estudiante seleccionar(Integer id);
    public void actualizar(Estudiante estudiante);
    public void eliminar(Integer id);


}

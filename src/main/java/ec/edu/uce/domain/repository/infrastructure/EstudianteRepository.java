package ec.edu.uce.domain.repository.infrastructure;

import ec.edu.uce.domain.model.Estudiante;

public interface EstudianteRepository {


    public void crear(Estudiante estudiante);
    public Estudiante seleccionar(Integer id);
    public void actualizar(Estudiante estudiante);
    public void elimiar(Integer id);


}

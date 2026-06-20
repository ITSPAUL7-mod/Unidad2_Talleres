package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Materia;

public interface MateriaRepository {

    public void crearMateria(Materia materia);

    public Materia consultarPorID(String id);
}

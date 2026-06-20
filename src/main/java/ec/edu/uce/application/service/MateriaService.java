package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.infrastructure.repository.MateriaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class MateriaService {

    @Inject
    private MateriaRepositoryImpl mr;

    public void crearMateria(Materia materia){

        this.mr.crearMateria(materia);

    }

    public Materia consultarMateriaPorId(String id){
        return this.mr.consultarPorID(id);
    }
}
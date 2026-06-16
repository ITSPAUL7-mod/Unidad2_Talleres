package ec.edu.uce.application.service;

import java.time.LocalDate;

import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.infrastructure.repository.EmpleadoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
//Nivel de clase o metodo
//un conjunto de instrucciones que se ejecuta de manera 
//completa e integra o no se ejecuta ninguna de las intruscciones
//@Transactional
public class EmpleadoService {


    @Inject
    private EmpleadoRepositoryImpl em;
    @Inject 
    private CiudadanoService cs;

    @Transactional
    public void crearEmpleado(Empleado  empleado){
/* 
        Ciudadano c = new Ciudadano();
        c.setNombre("Pedro");
        LocalDate date = LocalDate.of(2000, 5, 10);
        c.setFechaNacimiento(date);
        cs.crearCiudadano(c);
        c.setNombre("Manuel");
        empleado.setCiudadano(c);
*/
        this.em.crear(empleado);

    }
}

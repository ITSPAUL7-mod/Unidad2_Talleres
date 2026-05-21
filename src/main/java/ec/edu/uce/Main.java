package ec.edu.uce;

import java.time.LocalDate;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Estudiante;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
 
@QuarkusMain
public class Main {
    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }
 
    public static class App implements QuarkusApplication   {
       
       @Inject
       private EstudianteService estudianteService;
       
        @Override
        public int run(String... args) throws Exception {
            
            System.out.println("Conexion a la base de datos POSTGRES!");
            /* 
            //Creacion de un nuevo Estudiante
            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("Jhon");
            estudiante.setApellido("Cordova");
            estudiante.setFechaNacimiento(LocalDate.of(2002, 5, 17));
            estudiante.setGenero("M");*/
            
            //Guardar un nuevo estudiante
            //System.out.println("Guardando un nuevo Estudiante...");
            //estudianteService.guardar(estudiante);

            //Eliminar un estudiante por ID
            //System.out.println("Eliminamos al Estudiante por ID");
            //studianteService.eliminar(2);
            
            //Metodo Actualizar
            System.out.println("Actualizar los Datos por ID...");
            Estudiante estudiante2 = this.estudianteService.buscarPorId(4);
            estudiante2.setNombre("Alex");
            this.estudianteService.actualizar(estudiante2);

            //Buscar al Estudiante por ID
            System.out.println("Buscando Estudiante por ID...");
            System.out.println(estudianteService.buscarPorId(4).toString());

            return 0;
        }
   
       
    }
}
 
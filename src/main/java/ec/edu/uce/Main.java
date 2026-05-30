package ec.edu.uce;

import java.time.LocalDate;
import java.util.List;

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

    public static class App implements QuarkusApplication {

        @Inject
        private EstudianteService estudianteService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexión a la base de datos POSTGRES!");
/* 
            // NamedQuery
            System.out.println("\nBusca estudiantes por género (NamedQuery):");

            List<Estudiante> estudiantes = estudianteService.consultarPorGenero("M");

            for (Estudiante e : estudiantes) {
                System.out.println(e);
            }

            // TypedQuery
            System.out.println("\nBusca estudiantes por género (TypedQuery):");

            List<Estudiante> estudiantesTyped = estudianteService.consultarPorGeneroTyped("F");

            for (Estudiante e : estudiantesTyped) {
                System.out.println(e);
            }

            System.out.println("\nBuscar estudiantes por rango de fechas:");

            LocalDate fechaInicio = LocalDate.of(2003, 1, 1);
            LocalDate fechaFin = LocalDate.of(2005, 12, 31);

            List<Estudiante> estudiantesPorFecha = estudianteService.consultarPorFechas(fechaInicio, fechaFin);

            for (Estudiante e : estudiantesPorFecha) {
                System.out.println(e);
            }


            System.out.println("\nContar Estudiantes...");

            Long estudiantes = estudianteService.consultarContador();
            
            System.out.println(estudiantes);

*/
            System.out.println("\nConsultar Estudiantes por NativeQUERY...");

            List<Estudiante> estudiantes = estudianteService.consultarTodosNative();

            for (Estudiante e : estudiantes) {
                System.out.println(e);
            }


            return 0;
        }
    }
}
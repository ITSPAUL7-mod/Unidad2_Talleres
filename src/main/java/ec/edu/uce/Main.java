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

            //CriteriAPIQuery
            System.out.println("Consultar Estudiantes por CriteriaAPIQuery...");

            List<Estudiante> estudiantes = estudianteService.consultarEstudiantesCriteria();

            for (Estudiante e : estudiantes) {
                System.out.println(e);
            }

            System.out.println("Consultar Estudiantes por NOMBRE por CriteriaAPIQuery...");

            List<Estudiante> estudiantes1 = estudianteService.consultarPorNombreCriteria("Paul");

            for (Estudiante e : estudiantes1) {
                System.out.println(e);
            }

           //nombreapellido
            System.out.println("Consulta Dinamica Nombre y Apellido CriteriaAPIQuery...");

            List<Estudiante> estudiantes2 = estudianteService.consultarDinamicaCriteria("Paul", "Aguas");

            for (Estudiante e : estudiantes2) {
                System.out.println(e);
            }
           //nombrenull
           System.out.println("Consulta Dinamica Nombre y null CriteriaAPIQuery...");

            List<Estudiante> estudiantes3 = estudianteService.consultarDinamicaCriteria("Paul", null);

            for (Estudiante e : estudiantes3) {
                System.out.println(e);
            }
           //nullapellido

           System.out.println("Consulta Dinamica null y Apellido CriteriaAPIQuery...");

            List<Estudiante> estudiantes4 = estudianteService.consultarDinamicaCriteria(null, "Aguas");

            for (Estudiante e : estudiantes4) {
                System.out.println(e);
            }
           //nullnull
           
           System.out.println("Consulta Dinamica NULL CriteriaAPIQuery...");

            List<Estudiante> estudiantes5 = estudianteService.consultarDinamicaCriteria(null, null);

            for (Estudiante e : estudiantes5) {
                System.out.println(e);
            }
            return 0;
        }
    }
}
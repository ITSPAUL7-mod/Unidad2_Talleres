package ec.edu.uce;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Ciudadano;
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
        private CiudadanoService cs;
        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexión a la base de datos POSTGRES!");

            System.out.println("Crear Ciudadano");

            Ciudadano c1 = new Ciudadano();
            c1.setNombre("Juan Pérez");
            c1.setFechaNacimiento(LocalDate.of(2000, 5, 10));


            cs.crearCiudadano(c1);
            System.out.println(c1);
            return 0;
        }
    }
}
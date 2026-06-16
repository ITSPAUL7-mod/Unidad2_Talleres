package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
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

        @Inject
        private EmpleadoService es;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexión a la base de datos POSTGRES!");
            
            Ciudadano c = new Ciudadano();
            c.setNombre("Nelly");
            c.setFechaNacimiento(LocalDate.of(2020, 6, 20));

            Empleado e = new Empleado();
            e.setSalario(null);
            e.setFechaIngreso(LocalDate.now());

            // 🔥 aquí se enlaza
            e.setCiudadano(c);

            // 🔥 guarda TODO (empleado + ciudadano)
            es.crearEmpleado(e);

            return 0;
        }
    }
}
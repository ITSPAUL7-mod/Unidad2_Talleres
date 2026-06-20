package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.model.Pedido;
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
        private AlumnoService as;

        @Inject
        private MateriaService ms;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexión a la base de datos POSTGRES!");
            /*
             * //2 ejemplos de ManyToMany
             * 
             * //1 Ejemplo
             * 
             * //Alumno tomo 2 materias
             * Alumno a = new Alumno();
             * a.setNombre("Paul");
             * 
             * Materia m = new Materia();
             * m.setNombre("Fisica");
             * m.setCreditos(4);
             * 
             * Materia m1 = new Materia();
             * m1.setNombre("Fisica II");
             * m1.setCreditos(3);
             * 
             * List<Materia> materias = new ArrayList<>();
             * materias.add(m);
             * materias.add(m1);
             * 
             * a.setMaterias(materias);
             * 
             * //Insert mediane service de alumno
             * as.crearAlumno(a);
             * 
             * //2 Ejemplo
             * Materia m2 = new Materia();
             * m2.setNombre("Programacion Avananzada II");
             * m2.setCreditos(4);
             * 
             * Alumno a1 = new Alumno();
             * a1.setNombre("Jhon");
             * a1.setMaterias(List.of(m2));
             * 
             * Alumno a2 = new Alumno();
             * a2.setNombre("Andy");
             * a2.setMaterias(List.of(m2));
             * 
             * List<Alumno> alumnos = new ArrayList<>();
             * alumnos.add(a1);
             * alumnos.add(a2);
             * m2.setAlumnos(alumnos);
             * 
             * //Service de materia
             * ms.crearMateria(m2);
             */
            // consultar dentro del service de materia
            // un query que consulte por id de materia

            System.out.println("Consultando la Materia por ID:");
            Materia m = ms.consultarMateriaPorId("4");
            System.out.println(m);

            // Imprimir los alumnos de esa materia

            System.out.println("Alumnos de esa materia");

            for (Alumno p : m.getAlumnos()) {
                System.out.println(p);
            }

            //alumno por id query, imprimir todas la materias del alumno
            System.out.println("Consultando el Alumno por ID::");
            Alumno a = as.consultarPorId("4");
            System.out.println(a);

            System.out.println("Materias del Alumno");
            for(Materia m1: a.getMaterias()){
                System.out.println(m1);

            }
            return 0;
        }
    }
}
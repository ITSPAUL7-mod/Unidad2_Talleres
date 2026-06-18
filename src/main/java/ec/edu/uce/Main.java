package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Empleado;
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
        private ClienteService cs;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Conexión a la base de datos POSTGRES!");
            
            Cliente c = new Cliente();
            c.setNombre("Nelly");
            c.setCedula("1727789450");

            Pedido p = new Pedido();
            p.setTotal(250.0);
            p.setCliente(c);
            p.setFecha(LocalDate.of(2026, 10, 15));

            Pedido p2 = new Pedido();
            p2.setTotal(350.0);
            p2.setCliente(c);
            p2.setFecha(LocalDate.of(2026, 11, 25));

            List<Pedido> pedidos = new ArrayList<>();
            pedidos.add(p);
            pedidos.add(p2);


            c.setPedidos(pedidos);

            cs.crearCliente(c);

            return 0;
        }
    }
}
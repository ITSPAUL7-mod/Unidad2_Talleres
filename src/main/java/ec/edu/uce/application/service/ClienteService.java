package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.infrastructure.repository.ClienteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ClienteService {

    @Inject
    private ClienteRepositoryImpl ci;
    public void crearCliente(Cliente cliente){

        this.ci.crearCliente(cliente);

    }
}

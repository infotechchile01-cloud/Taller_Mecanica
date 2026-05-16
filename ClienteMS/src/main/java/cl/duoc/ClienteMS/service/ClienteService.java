package cl.duoc.ClienteMS.service;

import org.springframework.beans.factory.annotation.Autowired;

import cl.duoc.ClienteMS.model.Cliente;
import cl.duoc.ClienteMS.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;



@Service
public class ClienteService {
    
    @Autowired
    private  ClienteRepository clienteRepository;

     //Guardar un nuevo cliente
    public Cliente guardarClientes(Cliente cliente) {

        if (cliente.getDireccion() != null) {
            cliente.getDireccion().setCliente(cliente);
        }

        if (cliente.getContacto() != null) {
            cliente.getContacto().setCliente(cliente);
        }

        return clienteRepository.save(cliente);
    }

    //Listado de clientes
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    //Buscar un cliente por ID
    public Cliente buscarClientePorId(Integer id) {

        return clienteRepository.findById(id).
        orElseThrow(() -> new RuntimeException("No hay este cliente"));
    }

    //Buscar cliente por RUT
    public Cliente buscarClientePorRut(String rut) {

        return clienteRepository.findByRut(rut)
        .orElseThrow(() -> new RuntimeException("Este cliente no existe"));
    }

    //Actualizar un cliente existente
    public Cliente actualizar(Integer id, Cliente clienteActualizado) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        
        cliente.setNombre(clienteActualizado.getNombre());
        cliente.setApellido(clienteActualizado.getApellido());
        cliente.setRut(clienteActualizado.getRut());

        if (clienteActualizado.getDireccion() != null) {
            clienteActualizado.getDireccion().setCliente(cliente);
            cliente.setDireccion(clienteActualizado.getDireccion());
        }

        if (clienteActualizado.getContacto() != null) {
            clienteActualizado.getContacto().setCliente(cliente);
            cliente.setContacto(clienteActualizado.getContacto());
        }

        return clienteRepository.save(cliente);
    }

    // Eliminar un cliente por ID
    public void eliminar(Integer id) {
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("No existe este cliente");
        }
        clienteRepository.deleteById(id);
    }  
     

}

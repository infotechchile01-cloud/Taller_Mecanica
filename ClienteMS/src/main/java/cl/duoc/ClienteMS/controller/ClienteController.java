package cl.duoc.ClienteMS.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import cl.duoc.ClienteMS.dto.ClienteDTO;
import cl.duoc.ClienteMS.model.Cliente;
import cl.duoc.ClienteMS.service.ClienteService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;



@RestController
@RequestMapping("/clientes")

public class ClienteController {
      @Autowired
    private  ClienteService clienteService;

    //Listar clientes

    @GetMapping
    public ResponseEntity<List<Cliente>> listarClientes() {

        List<Cliente> clientes = clienteService.listarClientes();

        if (clientes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(clientes);

        
    }
    //Buscar por id

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarClientePorId(@PathVariable Integer id) {

        try {
            Cliente cliente = clienteService.buscarClientePorId(id);
            return ResponseEntity.ok(cliente);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }

    }

    //Buscar por RUT

    @GetMapping("/rut/{rut}")
    public ResponseEntity<Cliente> buscarClientePorRut(@PathVariable String rut) {

        try {
            Cliente cliente = clienteService.buscarClientePorRut(rut);
            return ResponseEntity.ok(cliente);

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }

    }
    
    //Guardar un nuevo cliente

    @PostMapping
    public ResponseEntity<Cliente> guardarCliente(@RequestBody Cliente cliente) {
        try {
            Cliente clienteGuardado = clienteService.guardarClientes(cliente);
            return ResponseEntity.ok(clienteGuardado);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }   

    //Actualizar un cliente existente

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizarCliente(@PathVariable Integer id, @RequestBody Cliente clienteActualizado) {
        try {
            Cliente clienteActualizados = clienteService.actualizar(id, clienteActualizado);
            return ResponseEntity.ok(clienteActualizados);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }   
    }

    //Eliminar un cliente

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Integer id) {
        try {
            clienteService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


    @GetMapping("/dto/{id}")
    public ResponseEntity<ClienteDTO> buscarDTO(@PathVariable Integer id) {

        try {
            Cliente cliente = clienteService.buscarClientePorId(id);

            ClienteDTO clienteDTO = new ClienteDTO();
            clienteDTO.setNombre(cliente.getNombre());
            clienteDTO.setApellido(cliente.getApellido());
            clienteDTO.setRut(cliente.getRut());


            return ResponseEntity.ok(clienteDTO);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }

    }

}

package cl.duoc.OrdenTrabajoMS.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import cl.duoc.OrdenTrabajoMS.repository.OrdenTrabajoRepository;
import cl.duoc.OrdenTrabajoMS.model.OrdenTrabajo;
import java.util.List;

@Service
public class OrdenTrabajoService {

    @Autowired
    private  OrdenTrabajoRepository ordenTrabajoRepository;

    //Guardar un nuevo vehiculo
    public OrdenTrabajo guardarOrdenTrabajo(OrdenTrabajo ordenTrabajo) {
        return ordenTrabajoRepository.save(ordenTrabajo);

    }   

      //Listarn todos los vehiculos
    public List<OrdenTrabajo> listarOrdenesTrabajo() {
        return ordenTrabajoRepository.findAll();
    }

    
    //Buscar un vehiculo por ID
    public OrdenTrabajo buscarOrdenTrabajoPorId(Integer id) {
        return ordenTrabajoRepository.findById(id).
        orElseThrow(() -> new RuntimeException("Orden de trabajo no encontrada con ID: " + id));
    }
    
    //Buscar un vehiculo por cliente_id
    public OrdenTrabajo buscarOrdenTrabajoPorClienteId(Integer clienteId) {
        return ordenTrabajoRepository.findByClienteId(clienteId).
        orElseThrow(() -> new RuntimeException("Orden de trabajo no encontrada con cliente_id: " + clienteId));
    }

    //Eliminar un vehiculo por ID
    public void deleteOrdenTrabajo(Integer id) {
        if (!ordenTrabajoRepository.existsById(id)) {
            throw new RuntimeException("Orden de trabajo no encontrada con ID: " + id);
        }
        ordenTrabajoRepository.deleteById(id);
    }   

    //Actualizar un vehiculo por ID
    public OrdenTrabajo actualizarOrdenTrabajo(Integer id, OrdenTrabajo ordenTrabajoActualizado) {
        OrdenTrabajo ordenTrabajoExistente = ordenTrabajoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden de trabajo no encontrada con ID: " + id));

        ordenTrabajoExistente.setClienteId(ordenTrabajoActualizado.getClienteId());
        ordenTrabajoExistente.setDescripcion(ordenTrabajoActualizado.getDescripcion());
        ordenTrabajoExistente.setFechaCreacion(ordenTrabajoActualizado.getFechaCreacion());
        ordenTrabajoExistente.setVehiculoId(ordenTrabajoActualizado.getVehiculoId());
        ordenTrabajoExistente.setEmpleadoId(ordenTrabajoActualizado.getEmpleadoId());

        return ordenTrabajoRepository.save(ordenTrabajoExistente);
    }   

}

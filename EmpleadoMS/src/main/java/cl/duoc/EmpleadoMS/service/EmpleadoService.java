package cl.duoc.EmpleadoMS.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import cl.duoc.EmpleadoMS.model.Empleado;
import cl.duoc.EmpleadoMS.repository.EmpleadoRepository;
import java.util.List;

@Service
public class EmpleadoService {

  @Autowired
    private  EmpleadoRepository empleadoRepository;

    //Guardar un nuevo empleado
    public Empleado guardarEmpleado(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    //Listar todos los empleados
    public List<Empleado> listarEmpleados() {
        return empleadoRepository.findAll();
    }

    //Buscar un empleado por ID
    public Empleado buscarEmpleadoPorId(Integer id) {
        return empleadoRepository.findById(id).
        orElseThrow(() -> new RuntimeException("Empleado no encontrado con ID: " + id));
    }

    //Buscar un empleado por RUT
    public Empleado buscarEmpleadoPorRut(String rut) {
        return empleadoRepository.findByRut(rut).
        orElseThrow(() -> new RuntimeException("Empleado no encontrado con RUT: " + rut));
    }
    //Actualizar un empleado
    public Empleado actualizarEmpleado(Integer id, Empleado empleadoActualizado) {
        
        return empleadoRepository.findById(id).map(empleado -> {
            empleado.setNombre(empleadoActualizado.getNombre());
            empleado.setApellido(empleadoActualizado.getApellido());
            empleado.setRut(empleadoActualizado.getRut());
            empleado.setCargo(empleadoActualizado.getCargo());
            empleado.setTelefono(empleadoActualizado.getTelefono());
            
            return empleadoRepository.save(empleado);
        })
        .orElseThrow(() -> new RuntimeException("Empleado no encontrado con ID: " + id));
    }
    //Eliminar un empleado
    public void eliminarEmpleado(Integer id) {
        Empleado empleado = empleadoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Empleado no encontrado con ID: " + id));

        empleadoRepository.delete(empleado);
    }


}

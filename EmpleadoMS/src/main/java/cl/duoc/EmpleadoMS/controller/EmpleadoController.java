package cl.duoc.EmpleadoMS.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import cl.duoc.EmpleadoMS.model.Empleado;
import cl.duoc.EmpleadoMS.service.EmpleadoService;

@RestController
@RequestMapping("/api/v1/empleados")

public class EmpleadoController {

    @Autowired
    private EmpleadoService empleadoService;

    //Listar Empleados

    @GetMapping
    public ResponseEntity<List<Empleado>> mostrarEmpleado(){
        List<Empleado> empleados = empleadoService.listarEmpleados();

        return  ResponseEntity.ok(empleados);
        
    }

    //Buscar Empleado

    @GetMapping("/{id}")
    public ResponseEntity<Empleado> buscarPorId(@PathVariable Integer id){

        
        try {
            Empleado empleado = empleadoService.buscarEmpleadoPorId(id);
            return ResponseEntity.ok(empleado);

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    //Buscar por RUT

    @GetMapping("/rut/{rut}")
    public ResponseEntity<Empleado> buscarPorRut(@PathVariable String rut){
        try {
            Empleado empleado = empleadoService.buscarEmpleadoPorRut(rut);
            return ResponseEntity.ok(empleado);

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    //Guardar   

    @PostMapping
    public ResponseEntity<Empleado> guardarEmpleado(@RequestBody Empleado empleado){

        Empleado nuevoEmpleado = empleadoService.guardarEmpleado(empleado);

        return ResponseEntity.ok(nuevoEmpleado);
    }


    //Actualizar

    @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizarEmpleado(@PathVariable Integer id, @RequestBody Empleado empleadoActualizado){
        try {
            Empleado empleado = empleadoService.actualizarEmpleado(id, empleadoActualizado);
            return ResponseEntity.ok(empleado);

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    //Eliminar

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEmpleado(@PathVariable Integer id){
        try {
            empleadoService.eliminarEmpleado(id);
            return ResponseEntity.noContent().build();

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

}
   
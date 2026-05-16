package cl.duoc.OrdenTrabajoMS.controller;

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
import cl.duoc.OrdenTrabajoMS.model.OrdenTrabajo;
import java.util.List;
import cl.duoc.OrdenTrabajoMS.service.OrdenTrabajoService;

@RestController
@RequestMapping("/api/v1/ordenes-trabajo")
public class OrdenTrabajoController {

    @Autowired
    private OrdenTrabajoService ordenTrabajoService;

    
    //Listar todos los ordenes de trabajo
    @GetMapping
    public ResponseEntity<List<OrdenTrabajo>> listarOrdenesTrabajo() {
        List<OrdenTrabajo> ordenes = ordenTrabajoService.listarOrdenesTrabajo();
        return ResponseEntity.ok(ordenes);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<OrdenTrabajo> buscarPorId(@PathVariable Integer id){

        
        try {
            OrdenTrabajo orden = ordenTrabajoService.buscarOrdenTrabajoPorId(id);
            return ResponseEntity.ok(orden);

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }

    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<OrdenTrabajo> buscarPorClienteId(@PathVariable Integer clienteId){

        
        try {
            OrdenTrabajo orden = ordenTrabajoService.buscarOrdenTrabajoPorClienteId(clienteId);
            return ResponseEntity.ok(orden);

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<OrdenTrabajo> guardarOrdenTrabajo(@RequestBody OrdenTrabajo ordenTrabajo) {

        OrdenTrabajo nuevaOrden = ordenTrabajoService.guardarOrdenTrabajo(ordenTrabajo);

        return ResponseEntity.ok(nuevaOrden);
    }  
    
    //Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarOrdenTrabajo(@PathVariable Integer id){
        try {
            ordenTrabajoService.deleteOrdenTrabajo(id);
            return ResponseEntity.noContent().build();

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    //Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<OrdenTrabajo> actualizarOrdenTrabajo(@PathVariable Integer id, @RequestBody OrdenTrabajo ordenTrabajo ){ 
        try {
            OrdenTrabajo ordenActualizada = ordenTrabajoService.actualizarOrdenTrabajo(id, ordenTrabajo);
            return ResponseEntity.ok(ordenActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


}

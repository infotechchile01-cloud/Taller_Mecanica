package cl.duoc.DiagnosticoMS.controller;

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
import cl.duoc.DiagnosticoMS.service.DiagnosticoService;
import cl.duoc.DiagnosticoMS.model.Diagnostico;
import java.util.List;

@RestController
@RequestMapping("/api/v1/diagnosticos")
public class DiagnosticoController {
    @Autowired
    private DiagnosticoService diagnosticoService;

    //Listar todos los diagnosticos 
    @GetMapping
    public ResponseEntity<List<Diagnostico>> listarDiagnosticos() {
        List<Diagnostico> diagnosticos = diagnosticoService.listarDiagnosticos();
        return ResponseEntity.ok(diagnosticos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Diagnostico> buscarPorId(@PathVariable Integer id){

        
        try {
            Diagnostico diagnostico = diagnosticoService.buscarDiagnosticoPorId(id);
            return ResponseEntity.ok(diagnostico);

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }

    }
    
    @GetMapping("/empleado/{empleadoId}")
    public ResponseEntity<List<Diagnostico>> buscarPorEmpleadoId(@PathVariable Integer empleadoId){

        List<Diagnostico> diagnosticos = diagnosticoService.buscarDiagnosticosPorEmpleadoId(empleadoId);

        return ResponseEntity.ok(diagnosticos);
    }

    @PostMapping
    public ResponseEntity<Diagnostico> guardarDiagnostico(@RequestBody Diagnostico diagnostico) {

        Diagnostico nuevoDiagnostico = diagnosticoService.guardarDiagnostico(diagnostico);

        return ResponseEntity.ok(nuevoDiagnostico);
    }  

    //Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Diagnostico> actualizarDiagnostico(@PathVariable Integer id, @RequestBody Diagnostico diagnostico) {
        try {
            Diagnostico diagnosticoActualizado = diagnosticoService.actualizarDiagnostico(id, diagnostico);
            return ResponseEntity.ok(diagnosticoActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarDiagnostico(@PathVariable Integer id) {
        try {
            diagnosticoService.eliminarDiagnostico(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }   
}

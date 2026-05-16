package cl.duoc.PagosMS.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.duoc.PagosMS.model.Pago;
import cl.duoc.PagosMS.service.PagoService;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    //Guardar un pago
    @PostMapping
    public ResponseEntity<Pago> guardarPago(@RequestBody Pago pago) {

        Pago nuevoPago = pagoService.guardarPago(pago);

        return ResponseEntity.ok(nuevoPago);
    }

    //Listar todos los pagos
    @GetMapping
    public ResponseEntity<List<Pago>> listarPagos() {

        List<Pago> pagos = pagoService.listarPagos();

        return ResponseEntity.ok(pagos);
    }

    //Buscar pago por repuesto ID
    @GetMapping("/repuesto/{repuestoId}")
    public ResponseEntity<Pago> buscarPagoPorRepuestoId(
            @PathVariable Integer repuestoId) {

        Pago pago = pagoService.buscarPagoPorRepuestoId(repuestoId);

        return ResponseEntity.ok(pago);
    }

    //Actualizar pago
    @PutMapping("/{id}")
    public ResponseEntity<Pago> actualizarPago(
            @PathVariable Integer id,
            @RequestBody Pago pagoActualizado) {

        Pago pago = pagoService.actualizarPago(id, pagoActualizado);

        return ResponseEntity.ok(pago);
    }

    //Eliminar pago
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPago(@PathVariable Integer id) {

        pagoService.eliminarPago(id);

        return ResponseEntity.noContent().build();
    }
}

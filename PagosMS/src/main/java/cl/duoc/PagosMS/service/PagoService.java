package cl.duoc.PagosMS.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import cl.duoc.PagosMS.repository.PagoRepository;
import cl.duoc.PagosMS.model.Pago;
import java.util.List;

@Service
public class PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    //Guardar un nuevo pago
    public Pago guardarPago(Pago pago) {

        Double total = calcularPagoTotal(
            pago,
            pago.getDescuento(),
            pago.getAbono()
        );

        pago.setTotal(total);

        return pagoRepository.save(pago);
    }

    //Listar todos los pagos
    public List<Pago> listarPagos() {
        return pagoRepository.findAll();
    }

    //Buscar pago por repuesto ID
    public Pago buscarPagoPorRepuestoId(Integer repuestoId) {

        return pagoRepository.findByRepuestoId(repuestoId)
            .orElseThrow(() ->
                new RuntimeException("Pago no encontrado con REPUESTO ID: " + repuestoId));
    }

    //Eliminar un pago
    public void eliminarPago(Integer id) {

        Pago pago = pagoRepository.findById(id)
            .orElseThrow(() ->
                new RuntimeException("Pago no encontrado con ID: " + id));

        pagoRepository.delete(pago);
    }

    //Actualizar un pago
    public Pago actualizarPago(Integer id, Pago pagoActualizado) {

        return pagoRepository.findById(id).map(pago -> {

            pago.setMontoManodeObra(pagoActualizado.getMontoManodeObra());
            pago.setMontoRepuestos(pagoActualizado.getMontoRepuestos());
            pago.setRepuestoId(pagoActualizado.getRepuestoId());
            pago.setReparacionId(pagoActualizado.getReparacionId());

            pago.setDescuento(pagoActualizado.getDescuento());
            pago.setAbono(pagoActualizado.getAbono());

            pago.setTipoPago(pagoActualizado.getTipoPago());

            Double total = calcularPagoTotal(
                pago,
                pago.getDescuento(),
                pago.getAbono()
            );

            pago.setTotal(total);

            return pagoRepository.save(pago);

        }).orElseThrow(() ->
            new RuntimeException("Pago no encontrado con ID: " + id));
    }

    //Calculos pago
    public Double calcularPagoTotal(Pago pago, Double descuento, Double abono) {

        Double total = pago.getMontoManodeObra() + pago.getMontoRepuestos();

        Double totalConDescuento = total - descuento;

        Double saldoPendiente = totalConDescuento - abono;

        return saldoPendiente;
    }
}




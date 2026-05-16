package cl.duoc.PagosMS.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PagoDTO {

    private Double montoManodeObra;

    private Double montoRepuestos;

    private Integer repuestoId;

    private Integer reparacionId;

    private Double descuento;

    private Double abono;

    private Integer tipoPagoId;
    
}

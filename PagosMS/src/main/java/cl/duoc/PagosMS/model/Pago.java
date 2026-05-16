package cl.duoc.PagosMS.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Table;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "pagos")

public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "montoManodeObra", nullable = false)
    private Double montoManodeObra;
    @Column(name = "montoRepuestos", nullable = false)
    private Double montoRepuestos;
    @Column(name = "repuesto_id", nullable = false)
    private Integer repuestoId;
    @Column(name = "reparacion_id", nullable = false)
    private Integer reparacionId;
    @Column(name = "descuento")
    private Double descuento;
    @Column(name = "abono")
    private Double abono;
    @Column(name = "total")
    private Double total;

    @ManyToOne(fetch = FetchType.LAZY)  
    @JoinColumn(name = "tipo_pago_id", nullable = false)
    private TipoPago tipoPago;

}

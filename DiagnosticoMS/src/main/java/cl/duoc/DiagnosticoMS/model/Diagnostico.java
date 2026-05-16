package cl.duoc.DiagnosticoMS.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Id;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "diagnosticos")
public class Diagnostico {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "descripcion", nullable = false)
    private String descripcion;
    @Column(name = "cliente_id", nullable = false)
    private Integer clienteId;
    @Column(name = "empleado_id", nullable = false)
    private Integer empleadoId;   

}

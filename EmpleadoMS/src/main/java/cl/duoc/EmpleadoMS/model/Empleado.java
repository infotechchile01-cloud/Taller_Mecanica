package cl.duoc.EmpleadoMS.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "empleados")
public class Empleado {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nombre", nullable = false)
    private String nombre;
    @Column(name = "apellido", nullable = false)
    private String apellido;
    @Column(name = "rut", nullable = false)
    private String rut;
    @Column(name = "telefono", nullable = false)
    private String telefono;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "cargo_id", nullable = false)
    private Cargo cargo;
}

package cl.duoc.ClienteMS.model;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "direcciones")
public class Direccion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "calle", nullable = false)
    private String calle;
    @Column(name = "ciudad", nullable = false)
    private String ciudad;
    @Column(name = "codigo_postal", nullable = false)
    private String codigoPostal;

    @OneToOne
    @JoinColumn(name = "cliente_id")
    @JsonBackReference(value = "cliente-direccion")
    private Cliente cliente;

}

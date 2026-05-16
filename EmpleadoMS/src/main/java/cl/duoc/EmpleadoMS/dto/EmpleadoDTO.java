package cl.duoc.EmpleadoMS.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor

public class EmpleadoDTO {
    
    private Integer id;
    private String nombre;
    private String apellido;
    private String rut;
    private String telefono;

    private Integer cargoId;
    private String cargoNombre;
}



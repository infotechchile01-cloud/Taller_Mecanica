package cl.duoc.DiagnosticoMS.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class DiagnosticoDTO {
    private Integer id;
    private Integer clienteId;
    private Integer empleadoId;

}

package cl.duoc.OrdenTrabajoMS.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrdenTrabajoDTO {
    private Integer id;
    private Integer clienteId;
    private Integer vehiculoId;
    private Integer empleadoId;

}

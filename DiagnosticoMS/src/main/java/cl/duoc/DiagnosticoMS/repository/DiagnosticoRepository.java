package cl.duoc.DiagnosticoMS.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;   
import org.springframework.stereotype.Repository;
import cl.duoc.DiagnosticoMS.model.Diagnostico;
import java.util.List;



@Repository
public interface DiagnosticoRepository extends JpaRepository<Diagnostico, Integer> {
    Optional<Diagnostico> findByClienteId(Integer clienteId);
    List<Diagnostico> findByEmpleadoId(Integer empleadoId);
}

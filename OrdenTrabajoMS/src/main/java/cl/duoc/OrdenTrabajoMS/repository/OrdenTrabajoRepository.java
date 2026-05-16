package cl.duoc.OrdenTrabajoMS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import cl.duoc.OrdenTrabajoMS.model.OrdenTrabajo;
import java.util.Optional;

@Repository
public interface OrdenTrabajoRepository extends JpaRepository<OrdenTrabajo, Integer> {
    Optional<OrdenTrabajo> findByClienteId(Integer clienteId);
}
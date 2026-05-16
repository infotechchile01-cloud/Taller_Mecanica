package cl.duoc.ClienteMS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import cl.duoc.ClienteMS.model.Direccion;
import java.util.Optional;


@Repository
public interface DireccioneRepository extends JpaRepository<Direccion, Integer> {
    Optional<Direccion> findByClienteId(Integer cliente_id);
}

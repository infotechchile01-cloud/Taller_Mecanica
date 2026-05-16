package cl.duoc.PagosMS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import cl.duoc.PagosMS.model.TipoPago;
import java.util.Optional;


@Repository
public interface TipoPagoRepository extends JpaRepository<TipoPago, Integer> {
    Optional<TipoPago> findByTipo(String tipo);
}
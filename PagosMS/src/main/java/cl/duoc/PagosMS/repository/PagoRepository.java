package cl.duoc.PagosMS.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import cl.duoc.PagosMS.model.Pago;
import java.util.Optional;


@Repository
public interface PagoRepository extends JpaRepository<Pago, Integer> {
    Optional<Pago> findByRepuestoId(Integer id);
}
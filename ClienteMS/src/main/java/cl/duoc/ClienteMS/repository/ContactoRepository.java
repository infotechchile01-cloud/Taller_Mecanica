package cl.duoc.ClienteMS.repository;
import cl.duoc.ClienteMS.model.Contacto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;



@Repository
public interface ContactoRepository extends JpaRepository<Contacto, Integer> {
    Optional<Contacto> findByClienteId(Integer cliente_id);
}

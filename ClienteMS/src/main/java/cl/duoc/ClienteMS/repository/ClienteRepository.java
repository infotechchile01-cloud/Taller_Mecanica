package cl.duoc.ClienteMS.repository;
import cl.duoc.ClienteMS.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;   
import org.springframework.stereotype.Repository;
import java.util.Optional;



@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    Optional<Cliente> findByRut(String cliente_rut);
}

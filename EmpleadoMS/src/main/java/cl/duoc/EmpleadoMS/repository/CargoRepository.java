package cl.duoc.EmpleadoMS.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import cl.duoc.EmpleadoMS.model.Cargo;

@Repository
public interface CargoRepository extends JpaRepository<Cargo, Integer> {
    Optional<Cargo> findByEmpleadosId(Integer Empleado_Id);
}

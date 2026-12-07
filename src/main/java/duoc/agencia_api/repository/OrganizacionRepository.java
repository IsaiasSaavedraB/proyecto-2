package duoc.agencia_api.repository;


import duoc.agencia_api.entity.Organizacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OrganizacionRepository extends JpaRepository<Organizacion, Long> {
    Optional<Organizacion> findByRut(String rut);
    boolean existsByRut(String rut);
}
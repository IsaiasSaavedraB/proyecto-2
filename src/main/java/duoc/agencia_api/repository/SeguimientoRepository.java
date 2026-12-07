package duoc.agencia_api.repository;

import duoc.agencia_api.entity.Seguimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SeguimientoRepository extends JpaRepository<Seguimiento, Long> {
    List<Seguimiento> findByOportunidadIdOrderByFechaHoraDesc(Long oportunidadId);
}
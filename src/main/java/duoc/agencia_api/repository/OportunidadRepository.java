package duoc.agencia_api.repository;

import duoc.agencia_api.entity.Oportunidad;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OportunidadRepository extends JpaRepository<Oportunidad, Long> {
    List<Oportunidad> findByEjecutivoId(Long ejecutivoId);
    List<Oportunidad> findByOrganizacionId(Long organizacionId);
    List<Oportunidad> findByEstado(String estado);
}
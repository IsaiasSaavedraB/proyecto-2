package duoc.agencia_api.repository;

import duoc.agencia_api.entity.Contacto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContactoRepository extends JpaRepository<Contacto, Long> {
    List<Contacto> findByOrganizacionId(Long organizacionId);
}
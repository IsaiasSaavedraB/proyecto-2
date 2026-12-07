package duoc.agencia_api.dto;

import duoc.agencia_api.domain.Rol;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponse {
    private Long id;
    private String nombre;
    private String email;
    private Rol rol;
    private String mensaje;
}
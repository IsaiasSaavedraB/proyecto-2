package duoc.agencia_api.service;

import duoc.agencia_api.domain.Rol;
import duoc.agencia_api.dto.LoginRequest;
import duoc.agencia_api.dto.LoginResponse;
import duoc.agencia_api.dto.RegistroRequest;
import duoc.agencia_api.dto.UsuarioResponse;
import duoc.agencia_api.entity.Usuario;
import duoc.agencia_api.exception.BusinessException;
import duoc.agencia_api.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UsuarioResponse registrarUsuarioNormal(RegistroRequest request) {
        return guardarConRol(request, Rol.USER);
    }

    public UsuarioResponse registrarAdmin(RegistroRequest request) {
        return guardarConRol(request, Rol.ADMIN);
    }

    private UsuarioResponse guardarConRol(RegistroRequest request, Rol rolAsignado) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("El correo ya se encuentra registrado", HttpStatus.CONFLICT);
        }

        Usuario nuevoUsuario = Usuario.builder()
                .nombre(request.getNombre())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .rol(rolAsignado)
                .build();

        Usuario guardado = usuarioRepository.save(nuevoUsuario);
        return mapearAResponse(guardado);
    }

    public List<UsuarioResponse> listarTodos() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::mapearAResponse)
                .toList();
    }

    public List<UsuarioResponse> listarPorRol(Rol rol) {
        return usuarioRepository.findByRol(rol)
                .stream()
                .map(this::mapearAResponse)
                .toList();
    }

    public LoginResponse autenticar(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BusinessException("Credenciales inválidas", HttpStatus.UNAUTHORIZED));

        if (!passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            throw new BusinessException("Credenciales inválidas", HttpStatus.UNAUTHORIZED);
        }

        return LoginResponse.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .rol(usuario.getRol())
                .mensaje("Inicio de sesión exitoso")
                .build();
    }

    private UsuarioResponse mapearAResponse(Usuario usuario) {
        return UsuarioResponse.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .rol(usuario.getRol())
                .build();
    }
}
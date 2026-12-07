package duoc.agencia_api.controller;

import duoc.agencia_api.entity.Seguimiento;
import duoc.agencia_api.repository.SeguimientoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seguimientos")
@CrossOrigin(origins = "*")
public class SeguimientoController {

    private final SeguimientoRepository repository;

    public SeguimientoController(SeguimientoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Seguimiento> listarTodos() {
        return repository.findAll();
    }

    @GetMapping("/oportunidad/{oportunidadId}")
    public List<Seguimiento> listarPorOportunidad(@PathVariable Long oportunidadId) {
        return repository.findByOportunidadIdOrderByFechaHoraDesc(oportunidadId);
    }

    @PostMapping
    public ResponseEntity<Seguimiento> crear(@RequestBody Seguimiento seguimiento) {
        Seguimiento guardado = repository.save(seguimiento);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }
}
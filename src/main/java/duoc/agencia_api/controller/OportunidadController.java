package duoc.agencia_api.controller;

import duoc.agencia_api.entity.Oportunidad;
import duoc.agencia_api.repository.OportunidadRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/oportunidades")
@CrossOrigin(origins = "*")
public class OportunidadController {

    private final OportunidadRepository repository;

    public OportunidadController(OportunidadRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Oportunidad> listarTodas() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Oportunidad> obtenerPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/ejecutivo/{ejecutivoId}")
    public List<Oportunidad> listarPorEjecutivo(@PathVariable Long ejecutivoId) {
        return repository.findByEjecutivoId(ejecutivoId);
    }

    @PostMapping
    public ResponseEntity<Oportunidad> crear(@RequestBody Oportunidad oportunidad) {
        if (oportunidad.getEstado() == null || oportunidad.getEstado().isBlank()) {
            oportunidad.setEstado("NUEVA");
        }
        Oportunidad guardada = repository.save(oportunidad);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Oportunidad> actualizar(@PathVariable Long id, @RequestBody Oportunidad datos) {
        return repository.findById(id).map(existente -> {
            existente.setTitulo(datos.getTitulo());
            existente.setOrganizacionId(datos.getOrganizacionId());
            existente.setContactoId(datos.getContactoId());
            existente.setEjecutivoId(datos.getEjecutivoId());
            existente.setMontoEstimado(datos.getMontoEstimado());
            existente.setFechaEvento(datos.getFechaEvento());
            existente.setUbicacion(datos.getUbicacion());
            existente.setTipoEvento(datos.getTipoEvento());
            existente.setPublicoEsperado(datos.getPublicoEsperado());
            existente.setEstado(datos.getEstado());
            existente.setPrioridad(datos.getPrioridad());
            existente.setNotas(datos.getNotas());
            existente.setFotoPath(datos.getFotoPath());
            return ResponseEntity.ok(repository.save(existente));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Endpoint para SupervisorPanelViewModel (reasignarEjecutivo)
    @PatchMapping("/{id}/reasignar")
    public ResponseEntity<Oportunidad> reasignarEjecutivo(
            @PathVariable Long id,
            @RequestBody Map<String, Long> body) {
        return repository.findById(id).map(existente -> {
            existente.setEjecutivoId(body.get("ejecutivoId")); // Permite null para dejar "Sin Asignar"
            return ResponseEntity.ok(repository.save(existente));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Endpoint para cambiar estado de la oportunidad
    @PatchMapping("/{id}/estado")
    public ResponseEntity<Oportunidad> actualizarEstado(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        String nuevoEstado = body.get("estado");
        if (nuevoEstado == null || nuevoEstado.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return repository.findById(id).map(existente -> {
            existente.setEstado(nuevoEstado);
            return ResponseEntity.ok(repository.save(existente));
        }).orElse(ResponseEntity.notFound().build());
    }
}
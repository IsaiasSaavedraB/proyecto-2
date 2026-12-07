package duoc.agencia_api.controller;

import duoc.agencia_api.entity.Organizacion;
import duoc.agencia_api.repository.OrganizacionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organizaciones")
@CrossOrigin(origins = "*")
public class OrganizacionController {

    private final OrganizacionRepository repository;

    public OrganizacionController(OrganizacionRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Organizacion> listarTodas() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Organizacion> obtenerPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Organizacion org) {
        if (repository.existsByRut(org.getRut())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Ya existe una organización con ese RUT");
        }
        Organizacion guardada = repository.save(org);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Organizacion> actualizar(@PathVariable Long id, @RequestBody Organizacion datos) {
        return repository.findById(id).map(existente -> {
            existente.setNombre(datos.getNombre());
            existente.setRut(datos.getRut());
            existente.setIndustria(datos.getIndustria());
            existente.setDireccion(datos.getDireccion());
            existente.setTelefono(datos.getTelefono());
            return ResponseEntity.ok(repository.save(existente));
        }).orElse(ResponseEntity.notFound().build());
    }
}
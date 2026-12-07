package duoc.agencia_api.controller;

import duoc.agencia_api.entity.Contacto;
import duoc.agencia_api.repository.ContactoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contactos")
@CrossOrigin(origins = "*")
public class ContactoController {

    private final ContactoRepository repository;

    public ContactoController(ContactoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Contacto> listarTodos() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contacto> obtenerPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/organizacion/{organizacionId}")
    public List<Contacto> listarPorOrganizacion(@PathVariable Long organizacionId) {
        return repository.findByOrganizacionId(organizacionId);
    }

    @PostMapping
    public ResponseEntity<Contacto> crear(@RequestBody Contacto contacto) {
        Contacto guardado = repository.save(contacto);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contacto> actualizar(@PathVariable Long id, @RequestBody Contacto datos) {
        return repository.findById(id).map(existente -> {
            existente.setOrganizacionId(datos.getOrganizacionId());
            existente.setNombre(datos.getNombre());
            existente.setCargo(datos.getCargo());
            existente.setCorreo(datos.getCorreo());
            existente.setTelefono(datos.getTelefono());
            return ResponseEntity.ok(repository.save(existente));
        }).orElse(ResponseEntity.notFound().build());
    }
}
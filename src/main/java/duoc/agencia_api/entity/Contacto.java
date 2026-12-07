package duoc.agencia_api.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "contactos")
@Data
public class Contacto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long organizacionId;

    @Column(nullable = false)
    private String nombre;

    private String cargo;
    private String correo;
    private String telefono;
}
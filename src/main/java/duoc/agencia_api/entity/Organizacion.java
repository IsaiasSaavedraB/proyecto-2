package duoc.agencia_api.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "organizaciones")
@Data
public class Organizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false, unique = true)
    private String rut;

    private String industria;
    private String direccion;
    private String telefono;
}
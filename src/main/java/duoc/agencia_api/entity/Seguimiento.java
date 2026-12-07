package duoc.agencia_api.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "seguimientos")
@Data
public class Seguimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long oportunidadId;

    @Column(nullable = false)
    private Long usuarioId;

    @Column(nullable = false)
    private String fechaHora;

    @Column(nullable = false)
    private String tipoGestion;

    @Column(nullable = false, length = 1000)
    private String descripcion;
}
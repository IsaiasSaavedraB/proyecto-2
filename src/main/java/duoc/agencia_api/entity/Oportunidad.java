package duoc.agencia_api.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "oportunidades")
@Data
public class Oportunidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private Long organizacionId;

    private Long contactoId;

    // Puede ser null si aún no tiene ejecutivo asignado
    private Long ejecutivoId;

    @Column(nullable = false)
    private Double montoEstimado;

    private String fechaEvento;
    private String ubicacion;
    private String tipoEvento;
    private Integer publicoEsperado;
    private String fechaCreacion;

    @Column(nullable = false)
    private String estado = "NUEVA";

    private String prioridad = "MEDIA";

    @Column(length = 1000)
    private String notas;

    private String fotoPath;
}
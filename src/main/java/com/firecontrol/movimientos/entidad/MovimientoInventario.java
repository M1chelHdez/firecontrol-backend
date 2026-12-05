package com.firecontrol.movimientos.entidad;
    import jakarta.persistence.*;
import lombok.*;
    @Entity @Table(name="movimientos")
    @Getter @Setter @NoArgsConstructor
    public class MovimientoInventario {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
      @Column(nullable=false) private Long productoId;
  @Column(nullable=false) private String tipo;
  @Column(nullable=false) private java.math.BigDecimal cantidad;
  private String motivo;
  private String referencia;
  @Column(nullable=false) private java.time.LocalDateTime fecha;
  private String usuario;
    }

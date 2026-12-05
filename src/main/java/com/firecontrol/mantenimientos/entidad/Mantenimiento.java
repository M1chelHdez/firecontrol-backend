package com.firecontrol.mantenimientos.entidad;
    import jakarta.persistence.*;
import lombok.*;
    @Entity @Table(name="mantenimientos")
    @Getter @Setter @NoArgsConstructor
    public class Mantenimiento {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
      @Column(nullable=false, unique=true) private String folio;
  private Long clienteId;
  @Column(nullable=false) private java.time.LocalDateTime fechaRecepcion;
  private java.time.LocalDateTime fechaEntrega;
  @Column(nullable=false) private String estado;
  private String observaciones;
  private String responsable;
    }

package com.firecontrol.sucursales.entidad;
    import jakarta.persistence.*;
import lombok.*;
    @Entity @Table(name="sucursales")
    @Getter @Setter @NoArgsConstructor
    public class Sucursal {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
      @Column(nullable=false) private Long clienteId;
  @Column(nullable=false) private String nombre;
  private String direccion;
  private String contacto;
  private String telefono;
  private Boolean activo;
    }

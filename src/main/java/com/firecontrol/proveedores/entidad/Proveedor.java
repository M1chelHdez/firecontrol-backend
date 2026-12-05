package com.firecontrol.proveedores.entidad;
    import jakarta.persistence.*;
import lombok.*;
    @Entity @Table(name="proveedores")
    @Getter @Setter @NoArgsConstructor
    public class Proveedor {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
      @Column(nullable=false) private String razonSocial;
  private String rfc;
  private String contacto;
  @Column(unique=true) private String correo;
  private String telefono;
  private String direccion;
  private Boolean activo;
    }

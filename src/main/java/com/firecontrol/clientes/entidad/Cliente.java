package com.firecontrol.clientes.entidad;
    import jakarta.persistence.*;
import lombok.*;
    @Entity @Table(name="clientes")
    @Getter @Setter @NoArgsConstructor
    public class Cliente {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
      @Column(nullable=false) private String nombre;
  private String rfc;
  @Column(unique=true) private String correo;
  private String telefono;
  private String direccion;
  private Boolean activo;
    }

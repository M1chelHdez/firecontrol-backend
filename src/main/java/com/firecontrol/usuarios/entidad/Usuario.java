package com.firecontrol.usuarios.entidad;
    import jakarta.persistence.*;
import lombok.*;
    @Entity @Table(name="usuarios")
    @Getter @Setter @NoArgsConstructor
    public class Usuario {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
      @Column(nullable=false) private String nombre;
  @Column(nullable=false, unique=true) private String correo;
  @Column(nullable=false, unique=true) private String nombreUsuario;
  private String contrasenaHash;
  @Column(nullable=false) private String rol;
  private Boolean activo;
    }

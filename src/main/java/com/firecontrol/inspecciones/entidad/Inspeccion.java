package com.firecontrol.inspecciones.entidad;
    import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
    @Entity @Table(name="inspecciones")
    @Getter @Setter @NoArgsConstructor
    public class Inspeccion {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
      @Column(nullable=false) private Long extintorId;
  @Column(nullable=false) private String tecnico;
  @Column(nullable=false) private java.time.LocalDateTime fecha;
  private Boolean ubicacionCorrecta;
  private Boolean accesoLibre;
  private Boolean senalizacion;
  private Boolean manometro;
  private Boolean manguera;
  @Column(name="seguro_y_sello") private Boolean seguroYSello;
  private Boolean cilindro;
  @Column(nullable=false) private String resultado;
  private String observaciones;
    }

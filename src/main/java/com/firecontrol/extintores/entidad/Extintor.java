package com.firecontrol.extintores.entidad;
    import jakarta.persistence.*;
import lombok.*;
    @Entity @Table(name="extintores")
    @Getter @Setter @NoArgsConstructor
    public class Extintor {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
      @Column(nullable=false, unique=true) private String codigo;
  @Column(unique=true) private String numeroSerie;
  @Column(nullable=false) private String tipo;
  private java.math.BigDecimal capacidadKg;
  private String marca;
  private Integer anioFabricacion;
  private Long clienteId;
  private Long sucursalId;
  private Long areaId;
  private java.time.LocalDate fechaAlta;
  private java.time.LocalDate ultimaInspeccion;
  private java.time.LocalDate ultimaRecarga;
  private java.time.LocalDate proximaRecarga;
  @Column(nullable=false) private String estado;
  @Column(unique=true) private String codigoQr;
  private Boolean activo;
    }

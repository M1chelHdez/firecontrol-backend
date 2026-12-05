package com.firecontrol.compartido;
import java.time.LocalDateTime;
public record RespuestaError(LocalDateTime fecha, int estado, String mensaje, String ruta) {}

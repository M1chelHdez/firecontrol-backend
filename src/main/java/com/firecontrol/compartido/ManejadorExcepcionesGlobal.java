package com.firecontrol.compartido;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
@RestControllerAdvice
public class ManejadorExcepcionesGlobal {
 @ExceptionHandler(RecursoNoEncontradoException.class)
 ResponseEntity<RespuestaError> noEncontrado(RecursoNoEncontradoException ex, HttpServletRequest req) {
  return respuesta(HttpStatus.NOT_FOUND, ex.getMessage(), req);
 }
 @ExceptionHandler({MethodArgumentNotValidException.class, ConstraintViolationException.class, IllegalArgumentException.class})
 ResponseEntity<RespuestaError> solicitudInvalida(Exception ex, HttpServletRequest req) {
  return respuesta(HttpStatus.BAD_REQUEST, ex.getMessage(), req);
 }
 @ExceptionHandler(Exception.class)
 ResponseEntity<RespuestaError> errorGeneral(Exception ex, HttpServletRequest req) {
  return respuesta(HttpStatus.INTERNAL_SERVER_ERROR, "Ocurrió un error interno.", req);
 }
 private ResponseEntity<RespuestaError> respuesta(HttpStatus status, String mensaje, HttpServletRequest req) {
  return ResponseEntity.status(status).body(new RespuestaError(LocalDateTime.now(), status.value(), mensaje, req.getRequestURI()));
 }
}

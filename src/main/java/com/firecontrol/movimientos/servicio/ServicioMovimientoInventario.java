package com.firecontrol.movimientos.servicio;
import com.firecontrol.movimientos.entidad.MovimientoInventario;
import com.firecontrol.movimientos.repositorio.RepositorioMovimientoInventario;
import com.firecontrol.productos.entidad.Producto;
import com.firecontrol.productos.repositorio.RepositorioProducto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
@Service
public class ServicioMovimientoInventario {
 private final RepositorioMovimientoInventario movimientos;
 private final RepositorioProducto productos;
 public ServicioMovimientoInventario(RepositorioMovimientoInventario movimientos, RepositorioProducto productos) { this.movimientos=movimientos; this.productos=productos; }
 public List<MovimientoInventario> listar() { return movimientos.findAll(); }
 @Transactional public MovimientoInventario registrar(MovimientoInventario m) {
  if (m.getCantidad()==null || m.getCantidad().compareTo(BigDecimal.ZERO)<=0) throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
  Producto p=productos.findById(m.getProductoId()).orElseThrow(()->new IllegalArgumentException("Producto no encontrado."));
  BigDecimal stock=p.getStockActual()==null?BigDecimal.ZERO:p.getStockActual();
  if ("ENTRADA".equalsIgnoreCase(m.getTipo())) p.setStockActual(stock.add(m.getCantidad()));
  else if ("SALIDA".equalsIgnoreCase(m.getTipo())) {
   if (stock.compareTo(m.getCantidad())<0) throw new IllegalArgumentException("Stock insuficiente para registrar la salida.");
   p.setStockActual(stock.subtract(m.getCantidad()));
  } else throw new IllegalArgumentException("El tipo debe ser ENTRADA o SALIDA.");
  m.setTipo(m.getTipo().toUpperCase()); m.setFecha(m.getFecha()==null?LocalDateTime.now():m.getFecha());
  productos.save(p); return movimientos.save(m);
 }
}

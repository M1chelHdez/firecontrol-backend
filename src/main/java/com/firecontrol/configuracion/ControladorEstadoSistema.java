package com.firecontrol.configuracion;
import java.time.LocalDateTime;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController @RequestMapping("/api/v1/sistema")
public class ControladorEstadoSistema {
 @GetMapping("/estado") public Map<String,Object> estado(){return Map.of("aplicacion","FireControl","estado","ACTIVO","fechaHora",LocalDateTime.now());}
}

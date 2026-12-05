package com.firecontrol.configuracion;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class ConfiguracionOpenApi {
 @Bean OpenAPI documentacionApi() { return new OpenAPI().info(new Info().title("FireControl API").version("0.3.0").description("API modular para la gestión de extintores, inspecciones, mantenimiento e inventario.")); }
}

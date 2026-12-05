package com.firecontrol.configuracion;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class ConfiguracionSeguridad {
 @Bean PasswordEncoder codificadorContrasenas() { return new BCryptPasswordEncoder(); }
 @Bean UserDetailsService usuariosLocales(@Value("${firecontrol.seguridad.usuario:admin}") String usuario,
   @Value("${firecontrol.seguridad.contrasena:FireControl_Local_2026!}") String contrasena,
   PasswordEncoder encoder) {
  return new InMemoryUserDetailsManager(User.withUsername(usuario).password(encoder.encode(contrasena)).roles("ADMIN").build());
 }
 @Bean SecurityFilterChain cadenaSeguridad(HttpSecurity http) throws Exception {
  return http.csrf(csrf -> csrf.disable())
   .authorizeHttpRequests(auth -> auth.requestMatchers("/actuator/health", "/swagger-ui/**", "/v3/api-docs/**").permitAll().anyRequest().authenticated())
   .httpBasic(Customizer.withDefaults()).build();
 }
}

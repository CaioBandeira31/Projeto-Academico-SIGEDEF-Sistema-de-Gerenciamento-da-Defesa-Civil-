package edu.sistema.sigedef.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration 
public class WebSecurityConfig {
  
  @Bean 
  public SecurityFilterChain configure(HttpSecurity http) throws Exception {

      return http.authorizeHttpRequests((authorize) -> {
        authorize.requestMatchers("/tel/**", "/css/**", "/imagens/**", "/js/**").permitAll();
        authorize.requestMatchers("/login", "/css/**", "/imagens/**").permitAll();
        authorize.requestMatchers("/", "/css/**", "/imagens/**").permitAll();
        authorize.requestMatchers("/termos", "/css/**", "/imagens/**", "/js/**").permitAll();
        authorize.requestMatchers("/denuncia", "/css/**", "/imagens/**", "/js/**").permitAll();
        authorize.requestMatchers("/previsao-de-tempo", "/css/**", "/imagens/**", "/js/**").permitAll();
        authorize.requestMatchers("/teste").permitAll();
        authorize.requestMatchers("/dashboard", "/css/**", "/imagens/**" ,"/js/**").hasRole("ADMIN");
        authorize.requestMatchers("/atualizando-cidade", "/css/**", "/imagens/**", "/js/**").hasRole("ADMIN");
        authorize.requestMatchers("/alertas",  "/css/**", "/imagens/**" ,"/js/**").hasAnyRole("ADMIN", "AGENT");
        authorize.requestMatchers("/novo-alerta",  "/css/**", "/imagens/**" ,"/js/**").hasAnyRole("ADMIN", "AGENT");
        authorize.requestMatchers("/excluir-alertas",  "/css/**", "/imagens/**" ,"/js/**").hasAllRoles("ADMIN", "AGENT");
        authorize.anyRequest().authenticated();
      })

      .formLogin(form -> form.loginPage("/login").permitAll()
      .defaultSuccessUrl("/", true))
      .logout(logout -> logout
      .logoutUrl("/logout")

      )

      .build();
  } 

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }
}

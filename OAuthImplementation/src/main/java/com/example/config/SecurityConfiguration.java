package com.example.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {


   /* @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // ✅ Updated syntax
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/login", "/home").permitAll()
                        .anyRequest().authenticated().and().formLogin().and().oauth2Login().and().csrf().disable()
                );
        return http.build();
    }*/
   @Bean
   public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
       http
               .csrf(csrf -> csrf.disable()) // ✅ correct placement
               .authorizeHttpRequests(auth -> auth
                       .requestMatchers("/redbus/", "/login", "/home").permitAll()
                       .anyRequest().authenticated()
               )
               .formLogin(withDefaults())     // ✅ properly placed outside of authorize
               .oauth2Login(withDefaults());  // ✅ properly placed outside of authorize

       return http.build();
   }

}

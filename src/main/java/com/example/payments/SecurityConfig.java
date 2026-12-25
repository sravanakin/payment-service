package com.example.payments;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
 @Bean SecurityFilterChain security(HttpSecurity http) throws Exception {
  return http.csrf(csrf->csrf.disable())
   .authorizeHttpRequests(auth->auth
    .requestMatchers("/actuator/health/**").permitAll()
    .requestMatchers(HttpMethod.GET,"/api/payments/**").hasAuthority("SCOPE_payments.read")
    .requestMatchers("/api/payments/**").hasAuthority("SCOPE_payments.write")
    .anyRequest().denyAll())
   .oauth2ResourceServer(oauth->oauth.jwt(jwt->{})).build();
 }
}

package com.example.payments.integrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;import org.springframework.beans.factory.annotation.Autowired;import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;import org.springframework.boot.test.context.SpringBootTest;import org.springframework.http.MediaType;import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc class PaymentIntegrationTest {
 @Autowired MockMvc mvc;
 @MockBean JwtDecoder jwtDecoder;
 @Test void createAndReplayIdempotently() throws Exception {
 String body="{\"amount\":100.00,\"currency\":\"INR\"}";
 mvc.perform(post("/api/payments").with(jwt().authorities(new org.springframework.security.core.authority.SimpleGrantedAuthority("SCOPE_payments.write"))).header("Idempotency-Key","integration-1").contentType(MediaType.APPLICATION_JSON).content(body)).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("SUCCESS"));
 mvc.perform(post("/api/payments").with(jwt().authorities(new org.springframework.security.core.authority.SimpleGrantedAuthority("SCOPE_payments.write"))).header("Idempotency-Key","integration-1").contentType(MediaType.APPLICATION_JSON).content(body)).andExpect(status().isOk());
 mvc.perform(post("/api/payments").with(jwt().authorities(new org.springframework.security.core.authority.SimpleGrantedAuthority("SCOPE_payments.write"))).header("Idempotency-Key","integration-1").contentType(MediaType.APPLICATION_JSON).content("{\"amount\":200,\"currency\":\"INR\"}")).andExpect(status().isConflict());
 }
 @Test void invalidAmountRejected() throws Exception {mvc.perform(post("/api/payments").with(jwt().authorities(new org.springframework.security.core.authority.SimpleGrantedAuthority("SCOPE_payments.write"))).header("Idempotency-Key","bad").contentType(MediaType.APPLICATION_JSON).content("{\"amount\":-1,\"currency\":\"INR\"}")).andExpect(status().isBadRequest());}
}

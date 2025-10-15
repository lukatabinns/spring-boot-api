package com.example.gateway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.web.server.SecurityWebFilterChain;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

@Configuration
public class GatewaySecurityConfig {

    @Value("${JWT_SECRET:verysecret_demo_shared_key_please_change}") private String secret;
//    @Bean public JwtDecoder jwtDecoder() {
//        byte[] key = secret.getBytes(StandardCharsets.UTF_8);
//        return NimbusJwtDecoder.withSecretKey(new SecretKeySpec(key, "HmacSHA256")).build();
//    }

    @Bean public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
        http.csrf().disable().authorizeExchange(ex -> ex.pathMatchers("/auth/**").permitAll().anyExchange().authenticated()).oauth2ResourceServer(o -> o.jwt());
        return http.build();
    }
}

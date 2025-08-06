package kh.edu.istad.mobileapi.security;

import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class KeycloakAdminConfig {

    @Bean
    public Keycloak keycloak(){
        return KeycloakBuilder
                .builder()
                .serverUrl("http://localhost:9999")
                .realm("main")
                .grantType(OAuth2Constants.CLIENT_CREDENTIALS)
                .clientId("admin-cli")
                .clientSecret("")
                .build();
    }
}

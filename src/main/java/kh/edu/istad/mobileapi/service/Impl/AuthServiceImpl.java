package kh.edu.istad.mobileapi.service.Impl;

import jakarta.ws.rs.core.Response;
import kh.edu.istad.mobileapi.dto.RegisterRequest;
import kh.edu.istad.mobileapi.dto.RegisterResponse;
import kh.edu.istad.mobileapi.repository.UserRepository;
import kh.edu.istad.mobileapi.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final Keycloak keycloak;
    private final UserRepository userRepository;

    @Override
    public RegisterResponse register(RegisterRequest registerRequest) {
        if (registerRequest.password().equals(registerRequest.confirmedPassword())){
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "Passwords do not match");
        }
        UserRepresentation user = new UserRepresentation();
        user.setUsername(registerRequest.userName());
        user.setEmail(registerRequest.email());
        user.setFirstName(registerRequest.firstName());
        user.setLastName(registerRequest.lastName());

        //This is the logic for set password
        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setType(CredentialRepresentation.PASSWORD);
        credential.setValue(registerRequest.password());

        user.setCredentials(List.of(credential));
        user.setEmailVerified(false);
        user.setEnabled(true);

        try(Response response = keycloak.realm("main").users().create(user)) {
            if (response.getStatus() == HttpStatus.CREATED.value()) {
                //Verifying Email
                List<UserRepresentation> userRepresentations = keycloak.realm("main")
                        .users()
                        .search(user.getUsername(), true);
                userRepresentations.stream()
                        .filter(userRepresentation -> userRepresentation.isEmailVerified().equals(false))
                        .findFirst()
                        .ifPresent(userRepresentation -> {
                            verify(userRepresentation.getId());
                        });
                return RegisterResponse.builder()
                        .username(user.getUsername())
                        .email(user.getEmail())
                        .firstname(user.getFirstName())
                        .lastname(user.getLastName())
                        .build();
            }
        }
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authentication failed");
    }

    @Override
    public void verify(String userId) {
        UserResource user = keycloak.realm("main").users().get(userId);
        user.sendVerifyEmail();

    }
}

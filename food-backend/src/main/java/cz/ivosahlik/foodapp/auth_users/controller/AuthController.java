package cz.ivosahlik.foodapp.auth_users.controller;


import cz.ivosahlik.foodapp.auth_users.dtos.LoginRequest;
import cz.ivosahlik.foodapp.auth_users.dtos.LoginResponse;
import cz.ivosahlik.foodapp.auth_users.dtos.RegistrationRequest;
import cz.ivosahlik.foodapp.auth_users.services.AuthService;
import cz.ivosahlik.foodapp.response.Response;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<Response<?>> register(@Valid @RequestBody RegistrationRequest registrationRequest) {
        return ResponseEntity.ok(authService.register(registrationRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<Response<LoginResponse>> login(@Valid @RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authService.login(loginRequest));
    }
}

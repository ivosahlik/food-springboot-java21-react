package cz.ivosahlik.foodapp.auth_users.services;

import cz.ivosahlik.foodapp.auth_users.dtos.LoginRequest;
import cz.ivosahlik.foodapp.auth_users.dtos.LoginResponse;
import cz.ivosahlik.foodapp.auth_users.dtos.RegistrationRequest;
import cz.ivosahlik.foodapp.response.Response;

public interface AuthService {
    Response<?> register(RegistrationRequest registrationRequest);
    Response<LoginResponse> login(LoginRequest loginRequest);
}

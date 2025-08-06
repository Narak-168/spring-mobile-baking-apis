package kh.edu.istad.mobileapi.service;

import kh.edu.istad.mobileapi.dto.RegisterRequest;
import kh.edu.istad.mobileapi.dto.RegisterResponse;

public interface AuthService {
    RegisterResponse register(RegisterRequest registerRequest);
    void verify(String userId);
}

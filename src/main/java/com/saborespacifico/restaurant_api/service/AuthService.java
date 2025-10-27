package com.saborespacifico.restaurant_api.service;

import com.saborespacifico.restaurant_api.dto.request.LoginRequest;
import com.saborespacifico.restaurant_api.dto.request.RegisterRequest;
import com.saborespacifico.restaurant_api.dto.response.LoginResponse;
import com.saborespacifico.restaurant_api.dto.response.ApiResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);

    ApiResponse<String> register(RegisterRequest request);

    ApiResponse<String> logout(String token);
}
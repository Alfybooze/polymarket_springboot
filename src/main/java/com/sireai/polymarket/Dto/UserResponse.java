package com.sireai.polymarket.Dto;

import com.sireai.polymarket.Models.Users;

import java.math.BigDecimal;

public record UserResponse(
        Long id,
        String username,
        String email,
        BigDecimal inGameCurrency
) {
    public static UserResponse from(Users user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getInGameCurrency()
        );
    }
}

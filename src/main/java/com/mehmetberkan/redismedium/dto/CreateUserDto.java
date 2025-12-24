package com.mehmetberkan.redismedium.dto;

public record CreateUserDto(
        String username,
        String password
) {
}

package com.mehmetberkan.redismedium.dto;

public record UpdateUserDto(
        Long id,
        String username,
        String password
) {
}

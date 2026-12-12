package com.example.approvaljwt.dto.user;




import com.example.approvaljwt.model.enums.Role;

/** Safe user view - passwordHash is intentionally NOT included. */
public record UserResponseDto(
        String id,
        String name,
        String email,
        Role role,
        boolean active,
        int activeRequestCount) {
}

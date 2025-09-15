package com.eaglebank.demo.users.dto;

import com.eaglebank.demo.users.model.Address;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record UserResponse(
        @NotNull String id,
        @NotNull String name,
        @NotNull Address address,
        @NotNull String phoneNumber,
        @NotNull String email,
        String createdTimestamp,
        String updatedTimestamp) {
}

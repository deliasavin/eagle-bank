package com.eaglebank.demo.users.dto;

import com.eaglebank.demo.users.model.Address;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;

@Builder
public record CreateUserRequest(
        @NotNull String name,
        @NotNull Address address,
        @NotNull @Pattern(regexp = "^\\+[1-9]\\d{1,14}$", message = "Must be a valid UK phone number") String phoneNumber,
        @NotNull String email) {
}

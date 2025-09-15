package com.eaglebank.demo.users.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;

@Embeddable
public record Address(
        @NotNull String Line1,
        @Nullable String line2,
        @Nullable String line3,
        @NotNull String town,
        @NotNull String county,
        @Column(name = "post_code")
        @NotNull String postCode) {

}

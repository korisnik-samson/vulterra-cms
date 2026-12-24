package com.citrixgate.vulterracms.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.List;

public record PricingTier(
        @NotBlank String name,
        @NotNull @PositiveOrZero BigDecimal price,
        @NotBlank String currency,
        String period,
        List<String> features
) { }

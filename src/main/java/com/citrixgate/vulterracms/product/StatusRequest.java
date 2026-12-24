package com.citrixgate.vulterracms.product;

import jakarta.validation.constraints.NotNull;

public record StatusRequest (@NotNull ProductStatus status, @NotNull Integer version) { }

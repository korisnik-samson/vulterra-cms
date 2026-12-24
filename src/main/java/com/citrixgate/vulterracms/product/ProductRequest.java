package com.citrixgate.vulterracms.product;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;
import java.util.UUID;

public record ProductRequest(
        @NotBlank @Size(max = 160)
        @Pattern(regexp = "[a-z0-9]+(-[a-z0-9]+)*", message = "use lowercase letters, numbers and hyphens")
        String slug,
        @NotBlank @Size(max = 160) String name,
        @Size(max = 255) String tagline,
        String summary,
        String body,
        @NotNull ProductType type,
        UUID clientId,
        List<@NotBlank String> features,
        List<@Valid PricingTier> pricingTiers,
        @Size(max = 160) String seoTitle,
        @Size(max = 320) String seoDescription,
        Integer version
) {

    @AssertTrue(message = "clientId is required for client products and isn't allowed for Vulterra products")
    public boolean isClientMatchingType() {
        return type == null || (type == ProductType.CLIENT) == (clientId != null);
    }

}

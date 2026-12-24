package com.citrixgate.vulterracms.product;

import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record ProductResponse(
        UUID id, String slug, String name, String tagline, String summary, String body,
        ProductType type, ProductStatus status, UUID clientId, String clientName,
        List<String> features, List<PricingTier> pricingTiers,
        String seoTitle, String seoDescription,
        Instant publishedAt, int version, Instant createdAt, Instant updatedAt
) {
    @Contract(pure = true)
    static @NonNull ProductResponse from(@NonNull Product product) {
        var client = product.getClient();

        return new ProductResponse(
                product.getId(), product.getSlug(), product.getName(), product.getTagline(), product.getSummary(), product.getBody(),
                product.getType(), product.getStatus(), client == null ? null : client.getId(), client == null ? null : client.getName(),
                product.getFeatures(), product.getPricingTiers(), product.getSeoTitle(), product.getSeoDescription(),
                product.getPublishedAt(), product.getVersion(), product.getCreatedAt(), product.getUpdatedAt());
    }
}

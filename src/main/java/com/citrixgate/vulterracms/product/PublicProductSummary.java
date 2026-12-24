package com.citrixgate.vulterracms.product;

import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.parameters.P;

import java.time.Instant;

public record PublicProductSummary(String slug, String name, String tagline, String summary,
                                   ProductType type, String clientName, Instant publishedAt) {

    @Contract("_ -> new")
    static @NonNull PublicProductSummary from(@NonNull Product product) {
        return new PublicProductSummary(
                product.getSlug(), product.getName(), product.getTagline(), product.getSummary(),
                product.getType(), product.getClient().getName(), product.getPublishedAt()
        );
    }

    static @Nullable String publicClientName(@NonNull Product product) {
        var client = product.getClient();

        return client != null && client.isPublicVisible() ? client.getName() : null;
    }

}

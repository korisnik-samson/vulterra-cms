package com.citrixgate.vulterracms.product;

import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;

import java.time.Instant;
import java.util.List;

public record PublicProduct(String slug, String name, String tagline, String summary, String body,
                            ProductType type, String clientName, List<String> features,
                            List<PricingTier> pricingTiers, String seoTitle, String seoDescription,
                            Instant publishedAt) {

    @Contract("_ -> new")
    static @NonNull PublicProduct from(@NonNull Product product) {
        return new PublicProduct(
                product.getSlug(), product.getName(), product.getTagline(), product.getSummary(),
                product.getBody(), product.getType(), PublicProductSummary.publicClientName(product),
                product.getFeatures(), product.getPricingTiers(), product.getSeoTitle(),
                product.getSeoDescription(), product.getPublishedAt()
        );
    }


}

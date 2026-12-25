package com.citrixgate.vulterracms.client;

import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;

import java.time.Instant;
import java.util.UUID;

public record ClientResponse(UUID id, String slug, String name, String industry, String website,
                             String logoUrl, boolean publicVisible, int version,
                             Instant createdAt, Instant updatedAt) {

    @Contract("_ -> new")
    static @NonNull ClientResponse from (@NonNull Client client) {
        return new ClientResponse(
                client.getId(), client.getSlug(), client.getName(), client.getIndustry(),
                client.getWebsite(), client.getLogoUrl(), client.isPublicVisible(),
                client.getVersion(), client.getCreatedAt(), client.getUpdatedAt()
        );
    }

}

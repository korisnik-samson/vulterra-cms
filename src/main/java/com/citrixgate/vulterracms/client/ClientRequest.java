package com.citrixgate.vulterracms.client;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ClientRequest(
        @NotBlank @Size(max = 160)
        @Pattern(regexp = "[a-z0-9]+(-[a-z0-9]+)*", message = "use lowercase letters, numbers and hyphens")
        String slug,
        @NotBlank @Size(max = 160) String name,
        @Size(max = 120) String industry,
        @Size(max = 255) @Pattern(regexp = "https?://\\S+", message = "must start with http:// or https://")
        String website,
        @Size(max = 255) @Pattern(regexp = "https?://\\S+", message = "must start with http:// or https://")
        String logoUrl,
        Boolean publicVisible,
        Integer version
) {
}

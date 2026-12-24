package com.citrixgate.vulterracms.product;

import java.math.BigDecimal;
import java.util.List;

public record PricingTier(
    String name, BigDecimal price, String currency,
    String period, List<String> features
) { }

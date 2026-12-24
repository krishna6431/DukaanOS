package com.dukaanos.shop;

import java.time.Instant;
import java.util.UUID;

public record Shop(
        UUID id,
        String name,
        String ownerName,
        ShopType type,
        String city,
        String upiId,
        String slug,
        Instant createdAt) {
}

package com.dukaanos.shop;

import java.time.Instant;
import java.util.UUID;

public record ShopResponse(
        UUID id,
        String name,
        String ownerName,
        ShopType type,
        String city,
        String slug,
        String storefrontUrl,
        Instant createdAt) {

    static ShopResponse from(Shop shop) {
        return new ShopResponse(
                shop.id(),
                shop.name(),
                shop.ownerName(),
                shop.type(),
                shop.city(),
                shop.slug(),
                "dukaanos.in/" + shop.slug(),
                shop.createdAt());
    }
}

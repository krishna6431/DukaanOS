package com.dukaanos.shop;

import java.time.Instant;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

/**
 * Shop creation and lookup.
 *
 * Storage is in-memory for now; it will move to PostgreSQL with a unique
 * constraint on slug when the database layer lands. The slug uniqueness rule
 * is enforced here so the API contract does not change later.
 */
@Service
public class ShopService {

    private final Map<String, Shop> shopsBySlug = new ConcurrentHashMap<>();

    public Shop createShop(CreateShopRequest request) {
        String slug = slugify(request.name());
        Shop shop = new Shop(
                UUID.randomUUID(),
                request.name().trim(),
                request.ownerName().trim(),
                request.type(),
                request.city().trim(),
                request.upiId() == null ? null : request.upiId().trim(),
                slug,
                Instant.now());

        Shop existing = shopsBySlug.putIfAbsent(slug, shop);
        if (existing != null) {
            throw new DuplicateShopSlugException(slug);
        }
        return shop;
    }

    public Optional<Shop> findBySlug(String slug) {
        return Optional.ofNullable(shopsBySlug.get(slug));
    }

    static String slugify(String name) {
        String slug = name.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-+|-+$", "");
        if (slug.isBlank()) {
            throw new IllegalArgumentException("Shop name must contain letters or numbers");
        }
        return slug;
    }
}

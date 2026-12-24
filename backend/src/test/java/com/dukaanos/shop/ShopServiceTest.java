package com.dukaanos.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ShopServiceTest {

    private final ShopService shopService = new ShopService();

    @Test
    void createsShopWithStorefrontSlug() {
        Shop shop = shopService.createShop(new CreateShopRequest(
                "Sharma Kirana Store", "Ramesh Sharma", ShopType.KIRANA, "Gurugram", "sharma@upi"));

        assertEquals("sharma-kirana-store", shop.slug());
        assertTrue(shopService.findBySlug("sharma-kirana-store").isPresent());
    }

    @Test
    void rejectsDuplicateSlug() {
        CreateShopRequest request = new CreateShopRequest(
                "Sharma Kirana Store", "Ramesh Sharma", ShopType.KIRANA, "Gurugram", null);
        shopService.createShop(request);

        assertThrows(DuplicateShopSlugException.class, () -> shopService.createShop(request));
    }

    @Test
    void slugifyRemovesSymbolsAndExtraSpaces() {
        assertEquals("priya-s-boutique", ShopService.slugify("  Priya's  Boutique!! "));
    }
}

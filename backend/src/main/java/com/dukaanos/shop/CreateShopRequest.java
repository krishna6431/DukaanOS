package com.dukaanos.shop;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateShopRequest(
        @NotBlank @Size(max = 120) String name,
        @NotBlank @Size(max = 120) String ownerName,
        @NotNull ShopType type,
        @NotBlank @Size(max = 80) String city,
        @Size(max = 80) String upiId) {
}

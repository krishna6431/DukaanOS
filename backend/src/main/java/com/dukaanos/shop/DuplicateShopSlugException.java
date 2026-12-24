package com.dukaanos.shop;

public class DuplicateShopSlugException extends RuntimeException {

    public DuplicateShopSlugException(String slug) {
        super("A shop with slug '" + slug + "' already exists");
    }
}

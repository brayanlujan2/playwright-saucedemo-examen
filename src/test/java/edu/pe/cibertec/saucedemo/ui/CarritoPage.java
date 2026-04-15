package edu.pe.cibertec.saucedemo.ui;

public class CarritoPage {
    public static final String CART_BADGE = ".shopping_cart_badge";
    public static final String CART_LINK = ".shopping_cart_link";
    public static final String CART_ITEM_NAME = "[data-test='inventory-item-name']";

    public static String addToCartButton(String productName) {
        String id = productName.toLowerCase().trim().replace(" ", "-");
        return "[data-test='add-to-cart-" + id + "']";
    }

    public static String removeButton(String productName) {
        String id = productName.toLowerCase().trim().replace(" ", "-");
        return "[data-test='remove-" + id + "']";
    }
}
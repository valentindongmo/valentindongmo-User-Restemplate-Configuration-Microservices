package com.order.Product_Service.exception;


public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Produit non trouvé avec l'id : " + id);
    }

    public ProductNotFoundException(String message) {
        super(message);
    }
}
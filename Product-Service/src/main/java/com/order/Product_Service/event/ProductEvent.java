package com.order.Product_Service.event;


public class ProductEvent {

    private String eventType;
    private Long productId;
    private String productName;
    private String description;
    private Double price;
    private Integer quantity;


    public ProductEvent() {}

    public String getEventType() { return eventType; }
    public Long getProductId() { return productId; }
    public String getProductName() { return productName; }
    public String getDescription() { return description; }
    public Double getPrice() { return price; }
    public Integer getQuantity() { return quantity; }


    public void setEventType(String eventType) { this.eventType = eventType; }
    public void setProductId(Long productId) { this.productId = productId; }
    public void setProductName(String productName) { this.productName = productName; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(Double price) { this.price = price; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}

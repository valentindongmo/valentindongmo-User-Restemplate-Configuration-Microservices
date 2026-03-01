package com.order.Product_Service.mapper;



import com.order.Product_Service.dto.ProductRequestDto;
import com.order.Product_Service.dto.ProductResponseDto;
import com.order.Product_Service.event.ProductEvent;
import com.order.Product_Service.model.ProductModel;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    // ✅ RequestDto → Entity
    public ProductModel toEntity(ProductRequestDto request) {
        ProductModel product = new ProductModel();
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setQuantity(request.quantity());
        product.setCategory(request.category());
        return product;
    }

    // ✅ Entity → ResponseDto
    public ProductResponseDto toResponse(ProductModel product) {
        return new ProductResponseDto(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getQuantity(),
                product.getCategory()
        );
    }

    // ✅ Entity → ProductEvent
    public ProductEvent toEvent(String eventType, ProductModel product) {
        ProductEvent event = new ProductEvent();
        event.setEventType(eventType);
        event.setProductId(product.getId());
        event.setProductName(product.getName());
        event.setDescription(product.getDescription());
        event.setPrice(product.getPrice());
        event.setQuantity(product.getQuantity());
        return event;
    }
}
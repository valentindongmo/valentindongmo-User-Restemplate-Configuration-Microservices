package com.order.Product_Service.service.ServiceImpl;

import com.order.Product_Service.dto.ProductRequestDto;
import com.order.Product_Service.dto.ProductResponseDto;
import com.order.Product_Service.exception.ProductNotFoundException;
import com.order.Product_Service.kafka.ProductProducer;
import com.order.Product_Service.mapper.ProductMapper;
import com.order.Product_Service.model.ProductModel;
import com.order.Product_Service.repository.ProductRepository;
import com.order.Product_Service.service.ProductService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductProducer productProducer;
    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductRepository productRepository, ProductProducer productProducer, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productProducer = productProducer;
        this.productMapper = productMapper;
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponseDto getProductById(Long id) {
        ProductModel product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return productMapper.toResponse(product);
    }

    @Override
    public ProductResponseDto createProduct(ProductRequestDto request) {
        ProductModel product = productMapper.toEntity(request);
        ProductModel saved = productRepository.save(product);
        productProducer.sendEvent(productMapper.toEvent("PRODUCT_CREATED", saved));

        return productMapper.toResponse(saved);
    }

    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto request) {
        ProductModel existing = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        existing.setName(request.name());
        existing.setDescription(request.description());
        existing.setPrice(request.price());
        existing.setQuantity(request.quantity());
        existing.setCategory(request.category());

        ProductModel updated = productRepository.save(existing);
        productProducer.sendEvent(productMapper.toEvent("PRODUCT_UPDATED", updated));

        return productMapper.toResponse(updated);
    }

    @Override
    public Boolean deleteProduct(Long id) {
        ProductModel existing = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        productRepository.deleteById(id);
        productProducer.sendEvent(productMapper.toEvent("PRODUCT_DELETED", existing));
        return true;
    }

    @Override
    public List<ProductResponseDto> getProductsByCategory(String category) {
        return productRepository.findAll()
                .stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .map(productMapper::toResponse)
                .collect(Collectors.toList());
    }
}
package com.example.Order_Service.service.ServiceClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.Order_Service.Dto.ProductDTO;

@Service
public class ProductServiceClient {

    @Autowired
    private RestTemplate restTemplate;

    public ProductDTO getProductById(Long productId) {
        // Utilisation du nom de service enregistré dans Eureka
        String url = "http://Product-Service" + productId;
        ResponseEntity<ProductDTO> response = restTemplate.getForEntity(url, ProductDTO.class);
        return response.getBody();
    }

}

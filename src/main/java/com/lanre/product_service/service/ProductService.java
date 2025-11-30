package com.lanre.product_service.service;


import com.lanre.product_service.dto.ProductRequest;
import com.lanre.product_service.model.Product;
import com.lanre.product_service.repository.ProductRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductService {

    private final ProductRepo productRepo;

    public ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    public void createProduct(ProductRequest request) {

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .build();

        productRepo.save(product);
        log.info("Product created: {}", product.getId());
    }
}

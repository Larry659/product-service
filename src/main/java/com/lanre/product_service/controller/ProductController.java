package com.lanre.product_service.controller;

import com.lanre.product_service.dto.ProductRequest;
import com.lanre.product_service.model.Product;
import com.lanre.product_service.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/v1/product")
public class ProductController {

private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createProduct(@RequestBody ProductRequest request) {
       productService.createProduct(request);
    }
}

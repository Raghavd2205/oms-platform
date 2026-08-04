package com.oms.product_service.product.service;

import com.oms.product_service.product.Dto.CreateProductRequest;
import com.oms.product_service.product.Dto.ProductResponse;
import com.oms.product_service.product.entity.Product;
import com.oms.product_service.product.enums.ProductStatus;
import com.oms.product_service.product.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductResponse createProduct(CreateProductRequest request){
        Product product = new Product().builder()
                .sku(request.getSku())
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .category(request.getCategory())
                .status(ProductStatus.ACTIVE)
                .build();
        Product savedProduct = this.productRepository.save(product);

        return ProductResponse.builder()
                .sku(savedProduct.getSku())
                .id(savedProduct.getId())
                .status(savedProduct.getStatus())
                .stock(savedProduct.getStock())
                .price(savedProduct.getPrice())
                .name(savedProduct.getName())
                .description(savedProduct.getDescription())
                .category(savedProduct.getCategory())
                .build();

    }
    public List<ProductResponse> viewProducts(String value){
        List<Product> products = this.productRepository.findProducts(value);
        return products.stream().map(this::toProductResponse).toList();
    }
    public ProductResponse toProductResponse(Product product){
        return ProductResponse.builder()
                .sku(product.getSku())
                .id(product.getId())
                .status(product.getStatus())
                .stock(product.getStock())
                .price(product.getPrice())
                .name(product.getName())
                .description(product.getDescription())
                .category(product.getCategory())
                .build();
    }
}

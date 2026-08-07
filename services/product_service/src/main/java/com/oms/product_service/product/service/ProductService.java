package com.oms.product_service.product.service;

import com.oms.product_service.common.exception.product.InsufficientStockException;
import com.oms.product_service.common.exception.product.ProductNotFoundException;
import com.oms.product_service.product.Dto.CreateProductRequest;
import com.oms.product_service.product.Dto.ProductResponse;
import com.oms.product_service.product.Dto.StockRequest;
import com.oms.product_service.product.entity.Product;
import com.oms.product_service.product.enums.ProductStatus;
import com.oms.product_service.product.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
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
    @Transactional
    public void reduceStock(StockRequest request, Long productID){
//        Product product = this.productRepository.findById(productID).orElseThrow(()-> new ProductNotFoundException(productID));
//        if (product.getStock() < request.getQuantity()) {
//            throw new InsufficientStockException(productID);
//        }
//        product.setStock(product.getStock()-request.getQuantity());
//        if(product.getStock() == 0){
//            product.setStatus(ProductStatus.OUT_OF_STOCK);
//        }
        int updatedRow = this.productRepository.reuceStock(productID,
                request.getQuantity(),
                ProductStatus.OUT_OF_STOCK);
        if(updatedRow == 0){
            Product product = this.productRepository.findById(productID).orElseThrow(()-> new ProductNotFoundException(productID));
            if (product.getStock() < request.getQuantity()) {
                throw new InsufficientStockException(productID);
            }
        }


    }
    @Transactional
    public void increaseStock(StockRequest request, Long productID){
        Product product = this.productRepository.findById(productID).orElseThrow(()-> new ProductNotFoundException(productID));
        System.out.println("product0"+product.getStock());
        product.setStock(product.getStock()+request.getQuantity());
        System.out.println("product"+product.getStock());
        if (product.getStatus() == ProductStatus.OUT_OF_STOCK) {
            product.setStatus(ProductStatus.ACTIVE);
        }

    }
    public ProductResponse getProductById(Long productId){
        Product product = this.productRepository.findById((productId)).orElseThrow(()-> new ProductNotFoundException(productId));
        return  toProductResponse(product);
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

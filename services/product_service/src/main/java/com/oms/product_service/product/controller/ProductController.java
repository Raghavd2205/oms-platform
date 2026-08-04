package com.oms.product_service.product.controller;

import com.oms.product_service.common.exception.auth.UnauthorizedException;
import com.oms.product_service.common.response.ApiResponse;
import com.oms.product_service.product.Dto.CreateProductRequest;
import com.oms.product_service.product.Dto.ProductResponse;
import com.oms.product_service.product.service.ProductService;
import com.oms.product_service.security.AuthenticatedUser;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/product")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    @Transactional
    public ApiResponse<ResponseEntity<ProductResponse>> createProduct(@Valid @RequestBody  CreateProductRequest request, @AuthenticationPrincipal AuthenticatedUser user){
        System.out.print("USer "+user.getRoles().get(0));
        if(!user.getRoles().getFirst().equals("ADMIN")){
            throw new UnauthorizedException();
        }
        return ApiResponse.created("Added Successfully",ResponseEntity.ok(productService.createProduct(request)));
    }
    @GetMapping("/{searchValue}")
    public ApiResponse<ResponseEntity<List<ProductResponse>>> SearchProducts(@PathVariable String searchValue){
        return ApiResponse.created("List of Product Successfully",ResponseEntity.ok(productService.viewProducts(searchValue)));
    }
//    ApiResponse<ResponseEntity<ProductResponse>>
}

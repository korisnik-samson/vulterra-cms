package com.citrixgate.vulterracms.product;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/products")
public class ProductAdminController {

    private final ProductService productService;

    @GetMapping
    List<ProductResponse> listProducts() { return productService.listProducts(); }

    @GetMapping("/{id}")
    ProductResponse getProductById(@PathVariable UUID id) { return productService.getProductById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ProductResponse createProduct(@Valid @RequestBody ProductRequest request) { return productService.createProduct(request); }

    @PutMapping("/{id}")
    ProductResponse updateProduct(@PathVariable UUID id, @Valid @RequestBody ProductRequest request) { return productService.updateProduct(id, request); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteProduct(@PathVariable UUID id) { productService.deleteProduct(id); }

    @PutMapping("/{id}/status")
    ProductResponse changeStatus(@PathVariable UUID id, @Valid @RequestBody StatusRequest req) {
        return productService.changeStatus(id, req);
    }

}

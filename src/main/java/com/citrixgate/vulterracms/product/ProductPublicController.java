package com.citrixgate.vulterracms.product;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public/products")
@RequiredArgsConstructor
public class ProductPublicController {

    private final ProductService service;

    @GetMapping
    List<PublicProductSummary> listProducts() { return service.listPublished(); }

    @GetMapping("/{slug}")
    PublicProduct get(@PathVariable String slug) { return service.getPublished(slug); }
}
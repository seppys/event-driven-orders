package com.example.inventory_service.infrastructure.inbound.rest;

import com.example.inventory_service.domain.model.Product;
import com.example.inventory_service.domain.port.in.ProductService;
import com.example.inventory_service.infrastructure.inbound.rest.dto.ProductRequest;
import com.example.inventory_service.infrastructure.inbound.rest.dto.ProductResponse;
import com.example.inventory_service.infrastructure.outbound.persistency.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final ProductMapper productMapper;

    @GetMapping
    public ResponseEntity<List<Product>> findAll() {
        return ResponseEntity.ok(productService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> findById(@PathVariable Long id) {
        Optional<Product> product = productService.findById(id);
        return product.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ProductResponse> save(@RequestBody ProductRequest productRequest) {
        Product product = productService.create(
                productRequest.name(),
                productRequest.description(),
                productRequest.price(),
                productRequest.stock()
        );

        return ResponseEntity.ok(ProductResponse.from(product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.ok().build();
    }
}

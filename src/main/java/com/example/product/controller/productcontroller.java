package com.example.product.controller;

import jakarta.validation.Valid;
import com.example.product.productDTO.productDTO;
import com.example.product.entity.product;
import com.example.product.service.productservice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class productcontroller {
    private final productservice productservice;

    public productcontroller(productservice productservice) {
        this.productservice = productservice;
    }

    @PostMapping
    public ResponseEntity<product> createProduct(@Valid @RequestBody productDTO productDTO) {
        product createdProduct = productservice.createProduct(productDTO);
        return ResponseEntity.created(URI.create("/api/products/" + createdProduct.getId())).body(createdProduct);
    }

    @GetMapping
    public ResponseEntity<List<product>> getAllProducts() {
        List<product> products = productservice.getAllProducts();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/search")
    public ResponseEntity<List<product>> searchProducts(@RequestParam String name) {
        List<product> products = productservice.searchProducts(name);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<product>> getProductsByCategory(@PathVariable String category) {
        List<product> products = productservice.getProductsByCategory(category);
        return ResponseEntity.ok(products);
    }

    @DeleteMapping("/{name}")
public ResponseEntity<String> deleteProductByName(@PathVariable String name) {
    productservice.deleteProductByName(name);
    String responseMessage = "Product with name '" + name + "' has been successfully deleted.";
    return ResponseEntity.ok(responseMessage);
}

}

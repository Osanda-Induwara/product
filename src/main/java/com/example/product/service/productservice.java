package com.example.product.service;
import com.example.product.productDTO.productDTO;
import com.example.product.entity.product;

import java.util.List;

public interface productservice {
    product createProduct(productDTO productDTO);
    List<product> getAllProducts();
    List <product> searchProducts(String name);
    List<product> getProductsByCategory(String category);
    void deleteProductByName(String name);
}

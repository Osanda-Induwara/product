package com.example.product.service;

import com.example.product.productDTO.productDTO;
import com.example.product.entity.product;
import com.example.product.repository.productrepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional

public class productserviceimpl implements productservice {
    private final productrepository productrepository;

    public productserviceimpl(productrepository productrepository) {
        this.productrepository = productrepository;
    }

    @Override
    public product createProduct(productDTO productDTO) {
        product product = new product();
        product.setName(productDTO.getName());
        product.setCategory(productDTO.getCategory());
        product.setPrice(productDTO.getPrice());
        product.setQuantity(productDTO.getQuantity());
        return productrepository.save(product);
    }

    @Override
    public List<product> getAllProducts() {
        return productrepository.findAll();
    }

    @Override
    public List<product> searchProducts(String name) {
        return productrepository.findAll().stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<product> getProductsByCategory(String category) {
        return productrepository.findByCategoryIgnoreCase(category);
    }

    @Override
    public void deleteProductByName(String name) {
        productrepository.deleteByNameIgnoreCase(name);
    }

}

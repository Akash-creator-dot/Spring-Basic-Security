package com.springsecurity.springsecurity.service;

import com.springsecurity.springsecurity.dto.ProductDto;
import com.springsecurity.springsecurity.entity.ProductsEntity;
import com.springsecurity.springsecurity.mapper.ProductsMapper;
import com.springsecurity.springsecurity.repository.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepo productRepo;

    // ✅ Constructor Injection (recommended)
    public ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    // ✅ Get all products
    public List<ProductDto> getAllProducts() {
        return productRepo.findAll()
                .stream()
                .map(ProductsMapper::todto)
                .toList();
    }

    // ✅ Search product by id
    public ProductDto getProductById(Long id) {
        ProductsEntity product = productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found!"));
        return ProductsMapper.todto(product);
    }

    // ✅ Add a product
    public ProductDto createProduct(ProductDto productDto) {
        // Convert DTO to Entity
        ProductsEntity entity = ProductsMapper.toentity(productDto);

        // Save entity in DB
        ProductsEntity savedEntity = productRepo.save(entity);

        // Convert back to DTO before returning
        return ProductsMapper.todto(savedEntity);
    }

    // ✅ Delete product by id
    public void deleteProduct(Long id) {
        if (!productRepo.existsById(id)) {
            throw new RuntimeException("Product not found!");
        }
        productRepo.deleteById(id);
    }
}
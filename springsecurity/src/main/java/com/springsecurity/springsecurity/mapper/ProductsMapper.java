package com.springsecurity.springsecurity.mapper;

import com.springsecurity.springsecurity.dto.ProductDto;
import com.springsecurity.springsecurity.entity.ProductsEntity;

import java.util.List;

public class ProductsMapper {
    public static ProductDto todto(ProductsEntity products) {
        return new ProductDto(products.getId(), products.getProductname(), products.getDescription());
    }
    public static ProductsEntity toentity(ProductDto products) {
      ProductsEntity productsEntity = new ProductsEntity();
      productsEntity.setDescription(products.getDescription());
      productsEntity.setProductname(products.getProductname());
      return productsEntity;
    }
}

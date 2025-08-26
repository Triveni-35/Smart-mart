package com.examly.springapp.service;
import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.ProductDTO;

public interface ProductService {

    ProductDTO addProduct(ProductDTO product);
    ProductDTO updateProduct(ProductDTO product, Long id);
    ProductDTO getProductById(Long id);
    List<ProductDTO> getAllProducts();
    List<ProductDTO> getProductsByCategory(String category);
    void deleteProduct(Long id);
    List<ProductDTO> getProductsByUserId(Long userId);
    Page<ProductDTO> getProductsByCategory(String category, int page, int size);


}

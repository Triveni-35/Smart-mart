package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.examly.springapp.exception.AdminNotFoundException;
import com.examly.springapp.exception.CategoryNotFoundException;
import com.examly.springapp.exception.DuplicateProductNameException;
import com.examly.springapp.exception.NotAuthorizedException;
import com.examly.springapp.exception.ProductNotFoundException;
import com.examly.springapp.model.Product;
import com.examly.springapp.model.ProductDTO;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.repository.UserRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepo productRepo;
    private final UserRepo userRepo;
    private final MapperService mapper;

    @Override
    public ProductDTO addProduct(ProductDTO product) {
        Product existingProduct = productRepo.findByName(product.getName());
        if (existingProduct != null) {
            throw new DuplicateProductNameException("Product Already exists");
        }
        Long adminId = product.getUser().getUserId();
        User admin = userRepo.findById(adminId).orElse(null);
        if (admin == null) {
            throw new AdminNotFoundException("Admin with ID " + adminId + " does not exist");
        }
        if (!admin.getUserRole().equals("ADMIN")) {
            throw new NotAuthorizedException("User not allowed to Add products");
        }
        Product dbObj = mapper.productDTOtoObj(product);
        dbObj.setUser(admin);
        productRepo.save(dbObj);
        return mapper.productObjtoDTO(dbObj);
    }

    @Override
    public ProductDTO updateProduct(ProductDTO product, Long id) {
        Product existingProduct = productRepo.findById(id).orElse(null);
        if (existingProduct == null) {
            throw new ProductNotFoundException("No product found with productid: " + id);
        }
        //added this
        Product duplicateProduct = productRepo.findByName(product.getName());
        if (duplicateProduct != null && !duplicateProduct.getProductId().equals(id)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Product already exists");
        }

        Product dbObj = mapper.productDTOtoObj(product);
        dbObj.setProductId(id);
        dbObj.setUser(existingProduct.getUser());
        productRepo.save(dbObj);
        return mapper.productObjtoDTO(dbObj);
    }


    @Override
    public ProductDTO getProductById(Long id) {
        Product existProduct = productRepo.findById(id).orElse(null);
        if (existProduct == null) {
            throw new ProductNotFoundException("No product found with productid: " + id);
        }
        return mapper.productObjtoDTO(existProduct);
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return productRepo.findAll().stream().map(mapper::productObjtoDTO).toList();
    }

    @Override
    public List<ProductDTO> getProductsByCategory(String category) {
        List<Product> existingCategoryProduct = productRepo.findByCategory(category);
        if (existingCategoryProduct.isEmpty()) {
            throw new CategoryNotFoundException("No category found with category name: " + category);
        }
        return existingCategoryProduct.stream().map(mapper::productObjtoDTO).toList();
    }

    @Override
    public void deleteProduct(Long id) {
        Product existingProduct = productRepo.findById(id).orElse(null);
        if (existingProduct == null) {
            throw new ProductNotFoundException("No product found with productid: " + id);
        }
        productRepo.deleteById(id);
    }

    public List<ProductDTO> getProductsByUserId(Long userId) {
        return productRepo.findByUser_UserId(userId).stream().map(mapper::productObjtoDTO).toList();
    }

   // adding new code
   public Page<ProductDTO> getProductsByCategory(String category, int page, int size) {
    PageRequest pageable = PageRequest.of(page, size);
    Page<Product> productPage = productRepo.findByCategory(category, pageable);
    return productPage.map(mapper::productObjtoDTO);
}

}

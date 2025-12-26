package com.app.product.service.impl;

import com.app.product.model.ProductModel;
import com.app.product.repository.ProductRepository;
import com.app.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Productimpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;

    public ProductModel saveProduct(ProductModel productModel) {
        return productRepository.save(productModel);
    }
    @Override
    public List<ProductModel> getAllProducts() {
        return productRepository.findAll();
    }
    @Override
    public ProductModel getProductById(long id) {
        Optional<ProductModel> productModel = productRepository.findById(id);
        if (productModel.isPresent()) {
            return productModel.get();
        } else {
            throw new RuntimeException("Product not found");
        }
    }
    @Override
    public ProductModel updateProduct(ProductModel productModel,long id) {
        ProductModel updateProduct = productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
        updateProduct.setName(productModel.getName());
        updateProduct.setDescription(productModel.getDescription());
        updateProduct.setPrice(productModel.getPrice());
        updateProduct.setQuantity(productModel.getQuantity());
        return productRepository.save(updateProduct);
    }
    @Override
    public void deleteProduct(long id) {
        productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
        productRepository.deleteById(id);
    }
}

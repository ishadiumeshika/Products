package com.app.product.service;

import com.app.product.model.ProductModel;

import java.util.List;

public interface ProductService {
    ProductModel saveProduct(ProductModel productModel);
    List<ProductModel> getAllProducts();
    ProductModel getProductById(long id);
    ProductModel updateProduct(ProductModel productModel,long id);
    void deleteProduct(long id);

}

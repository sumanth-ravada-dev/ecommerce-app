package com.stschool.ecommerce.service;

import com.stschool.ecommerce.exception.ProductExistsException;
import com.stschool.ecommerce.exception.ProductNotFoundException;
import com.stschool.ecommerce.model.Product;

import java.util.List;

public interface ProductService {

    //CRUD method
    Product save(Product product) throws ProductExistsException;
    Product getById(int id) throws ProductNotFoundException;
    List<Product> getAll();
    Product update(Product product) throws ProductNotFoundException;
    void delete(int id) throws ProductNotFoundException;
}

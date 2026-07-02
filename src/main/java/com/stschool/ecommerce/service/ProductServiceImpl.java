package com.stschool.ecommerce.service;

import com.stschool.ecommerce.exception.ProductExistsException;
import com.stschool.ecommerce.exception.ProductNotFoundException;
import com.stschool.ecommerce.model.Product;
import com.stschool.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;


    @Override
    public Product save(Product product) throws ProductExistsException {
        //1. check if the product exists with the same name
        //2. if exists throw ProductExistsException

        productRepository.findByName(product.getName()).ifPresent(p -> {
            throw new ProductExistsException("Product already exists with this name: " + product.getName());
        });
        //3. if not save the product
        //4. return the saved product
        return productRepository.save(product);
    }

    @Override
    public Product getById(int id) throws ProductNotFoundException {
        return productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
    }

    @Override
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    @Override
    public Product update(Product product) throws ProductNotFoundException {
        productRepository.findById(product.getId()).orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + product.getId()));
        return productRepository.update(product);

    }

    @Override
    public void delete(int id) throws ProductNotFoundException {
        productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
        productRepository.delete(id);
    }
}
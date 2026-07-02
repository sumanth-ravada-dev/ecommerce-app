
package com.stschool.ecommerce.repository;

import com.stschool.ecommerce.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ProductRepository {

    private final List<Product> products;

    //CRUD Methods
    public List<Product> findAll(){
        return products;
    }

    //findById
    public Optional<Product> findById(int id){
        return products.stream().filter(p -> p.getId() == id).findFirst();
    }
    //save
    public Product save(Product product){
        products.add(product);
        return product;
    }
    //update
    public Product update(Product product) {

        products.replaceAll(p -> p.getId() == product.getId() ? product : p);
        return product;
    }
    //delete
    public void delete(int id){
        products.removeIf(p -> p.getId() == id);
    }

    // findByName
    public Optional<Product> findByName(String name){
        return products.stream().filter(p -> p.getName().equals(name)).findFirst();
    }
}

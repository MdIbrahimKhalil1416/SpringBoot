package com.ibrahim.simpleWebApp.service;

import com.ibrahim.simpleWebApp.model.Product;
import com.ibrahim.simpleWebApp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Service
public class productService {

    @Autowired
    ProductRepo repo ;


//    List<Product> Products = new ArrayList<>(Arrays.asList(
//            new Product(101,"iphone",50000),
//            new Product(102,"oneplus",40000),
//            new Product(103,"samsung",60000)));

    public List<Product> getProducts(){

        return repo.findAll();
    }


    public Product getProductById(int productId) {
        return repo.findAllById(productId).orElse(new Product());
    }


     public void addProduct(Product prod){
       repo.save(prod);
     }

    public void updateProduct(Product prod){
        repo.save(prod);
    }


    public void deleteProduct(int productId){
        repo.deleteById(productId);
    }


}

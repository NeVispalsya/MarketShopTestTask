package com.stt.marketshoptesttask.service;

import com.stt.marketshoptesttask.entity.Product;
import com.stt.marketshoptesttask.repository.ProductRepository;
import com.stt.marketshoptesttask.status.ProductStatus;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repository;
    public Long createProduct(String name, double price){
        Product product = new Product();
        product.setName(name);
        product.setPrice(price);
        product.setStatus(ProductStatus.in_stock);
        System.out.println("Created product name: "+name+" price: "+price);
        return repository.save(product).getId();
    }
    public List<Product> getAllProducts(){
        List<Product> products = repository.findAll();
        if(products.isEmpty()){
            return Collections.emptyList();
        }
        System.out.println("List products : "+products);
        return products;
    }
    public Product getProductById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product with id: " + id + " do not found"));
    }
    public Product getProductByName(String name){
        return repository.findByName(name)
                .orElseThrow(() -> new EntityNotFoundException("Product " + name + " do not found"));
    }
    public void deleteById(Long id){
        if (repository.existsById(id)){
            repository.deleteById(id);
        }else{
            System.out.println("Product do not found");
        }
    }
    public void deletedAllProducts(){
        repository.deleteAll();
    }
}

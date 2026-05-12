package com.stt.marketshoptesttask.service;

import com.stt.marketshoptesttask.entity.Product;
import com.stt.marketshoptesttask.repository.ProductRepository;
import com.stt.marketshoptesttask.status.ProductStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;
    @InjectMocks
    private ProductService productService;

    @Test
    void createProduct() {
        Product savedProduct = new Product();
        savedProduct.setId(1L);
        savedProduct.setName("Cola");
        savedProduct.setPrice(10.0);
        savedProduct.setStatus(ProductStatus.in_stock);
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);
        Long resultId = productService.createProduct("Cola",10.0);
        assertEquals(1L,resultId);
    }
    @Test
    void getAllProducts() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Milk");

        Product product1 = new Product();
        product1.setId(2L);
        product1.setName("Bread");

        List<Product> products = new ArrayList<>();
        products.add(product);
        products.add(product1);

        when(productRepository.findAll()).thenReturn(products);

        List<Product> result = productService.getAllProducts();

        assertEquals(2, result.size());
        assertEquals("Milk", result.get(0).getName());
        assertEquals("Bread", result.get(1).getName());

    }

    @Test
    void getProductById() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Milk");

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        Product result = productService.getProductById(1L);

        assertEquals("Milk", result.getName());
    }

    @Test
    void deleteById() {
        when(productRepository.existsById(1L))
                .thenReturn(true);
        productService.deleteById(1L);
        verify(productRepository).deleteById(1L);
    }
}
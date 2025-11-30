package com.miniorm.app;

import com.miniorm.core.EntityManager;
import com.miniorm.dto.RegisterUserDto;
import com.miniorm.models.Product;
import com.miniorm.models.User;
import com.miniorm.service.ProductService;
import com.miniorm.service.UserService;

public class Main {
    public static void main(String[] args) {
        EntityManager entityManager = new EntityManager();
        UserService userService = new UserService(entityManager.getRepository(User.class));

        userService.createUser(new RegisterUserDto("John Doe", "john.doe@example.com", "password123"));
        userService.createUser(new RegisterUserDto("Jane Smith", "jane.smith@gmail.com", "securepass"));

        userService.listAllUsers().forEach(data -> {
            data.forEach((id, user) -> System.out.println("ID: " + id + ",\nUser: " + user));
        });
        System.out.println("--- Products ---");

        ProductService productService = new ProductService(entityManager.getRepository(Product.class));
        productService.createProduct(new com.miniorm.dto.RegisterProductDto("Laptop", "A high-end laptop", 1500.00, 10));
        productService.createProduct(new com.miniorm.dto.RegisterProductDto("Smartphone", "A latest model smartphone", 800.00, 25));
        productService.listAllProducts();
    }
}
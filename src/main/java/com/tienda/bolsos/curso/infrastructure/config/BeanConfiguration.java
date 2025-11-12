package com.tienda.bolsos.curso.infrastructure.config;

import com.tienda.bolsos.curso.application.*;

import com.tienda.bolsos.curso.domain.port.ICategoryRepository;
import com.tienda.bolsos.curso.domain.port.IOrderRepository;
import com.tienda.bolsos.curso.domain.port.IProductRepository;
import com.tienda.bolsos.curso.domain.port.IUserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public UserService userService(IUserRepository iUserRepository){
        return new UserService(iUserRepository);
    }

    @Bean
    public CategoryService categoryService(ICategoryRepository iCategoryRepository){
        return new CategoryService(iCategoryRepository);
    }

    @Bean
    public ProductService productService(IProductRepository iProductRepository, UploadFile uploadFile) {
        return new ProductService(iProductRepository, uploadFile);
    }

    @Bean
    public OrderService orderService(IOrderRepository iOrderRepository){
        return new OrderService(iOrderRepository);
    }

    @Bean
    public UploadFile uploadFile(){
        return new UploadFile();
    }
}

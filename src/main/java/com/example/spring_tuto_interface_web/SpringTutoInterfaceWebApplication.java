package com.example.spring_tuto_interface_web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import spring_shop_jpa.dao.ArticleRepository;
import spring_shop_jpa.dao.CategoryRepository;

@SpringBootApplication(scanBasePackages = {"com.example.spring_tuto_interface_web", "spring_shop_jpa"})
@EnableJpaRepositories(basePackages = "spring_shop_jpa.dao")
@EntityScan(basePackages = "spring_shop_jpa.entities")
public class SpringTutoInterfaceWebApplication {



    public static void main(String[] args) {

        SpringApplication.run(SpringTutoInterfaceWebApplication.class, args);
    }

}

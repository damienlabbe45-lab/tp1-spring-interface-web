package com.example.spring_tuto_interface_web;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import spring_shop_jpa.dao.ArticleRepository;
import spring_shop_jpa.dao.CategoryRepository;

@Component
public class Data implements CommandLineRunner {
    private  final CategoryRepository categoryRepository;
    private  final ArticleRepository articleRepository;

    public Data(CategoryRepository categoryRepository, ArticleRepository articleRepository) {
        this.categoryRepository = categoryRepository;
        this.articleRepository = articleRepository;
    }

    @Override
    public void run(String... args)
    {
        categoryRepository.insertCategory("Smartphone");
        categoryRepository.insertCategory("Tablette");
        categoryRepository.insertCategory("PC");

        long smartphoneId = categoryRepository.findCategoryIdByName("Smartphone");
        long tabletId = categoryRepository.findCategoryIdByName("Tablette");
        long pcId = categoryRepository.findCategoryIdByName("PC");

        articleRepository.insertArticle("Samsung", "", "GalaxyS42", smartphoneId, 1000.0);
        articleRepository.insertArticle("Apple", "", "iPhone 28,5 Perfect Pro Max Super", smartphoneId, 2000.0);
        articleRepository.insertArticle("Samsung", "", "SpaceTab", tabletId, 100.0);
        articleRepository.insertArticle("Apple", "", "ePad", tabletId, 99.99);
        articleRepository.insertArticle("Asus", "", "R510", pcId, 2000.0);
        articleRepository.insertArticle("MSI", "", "F2200X", pcId, 1000.0);
    }
}

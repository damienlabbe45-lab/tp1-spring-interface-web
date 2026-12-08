package spring_shop_jpa.service;

import org.springframework.stereotype.Service;
import spring_shop_jpa.dao.ArticleRepository;
import spring_shop_jpa.entities.Article;

import java.util.List;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }
}

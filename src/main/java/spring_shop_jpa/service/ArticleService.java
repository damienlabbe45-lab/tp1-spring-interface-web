package spring_shop_jpa.service;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import spring_shop_jpa.dao.ArticleRepository;
import spring_shop_jpa.entities.Article;
import utils.PaginatorApp;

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

    public Page<Article> getArticlesByPage(int page, int size) {
        PaginatorApp paginator = new PaginatorApp(page, 0,  size);
        return paginator.navigate(pageable -> articleRepository.findAll(pageable), page);
    }

    public Page<Article> searchArticles(String search, int page, int size) {
        PaginatorApp paginator = new PaginatorApp(page, 0,  size);
        return paginator.navigate(articleRepository::findByBrandContainsOrDescriptionContains, search, page);
    }

    public String deleteArticle(Long id) {
        String art = articleRepository.findById(id)
                .map(article -> {
                    String details = article.toString();
                    articleRepository.delete(article);
                    return details;
                })
                .orElse(null);
        return art;
    }
}

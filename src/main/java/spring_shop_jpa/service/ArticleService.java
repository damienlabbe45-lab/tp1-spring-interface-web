package spring_shop_jpa.service;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import spring_shop_jpa.dao.ArticleRepository;
import spring_shop_jpa.dao.CategoryRepository;
import spring_shop_jpa.entities.Article;
import spring_shop_jpa.entities.Category;
import utils.PaginatorApp;

import java.util.List;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public ArticleService(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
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

    public Page<Article> getArticlesByCategoryAndKeyword(long categoryId, String keyword, int page, int size) {
        Category category = categoryRepository.findById(categoryId);
        if (category == null) {
            return Page.empty();
        }
        PaginatorApp paginator = new PaginatorApp(page, 0, size);
        return paginator.navigate(
                pageable -> articleRepository.findByCategoryAndBrandOrDescription(category, keyword, pageable),
                page
        );
    }

    public Page<Article> getArticlesByCategory(long categoryId, int page, int size) {
        Category category = categoryRepository.findById(categoryId);
        if (category == null) {
            return Page.empty();
        }
        PaginatorApp paginator = new PaginatorApp(page, 0, size);
        return paginator.navigate(pageable -> articleRepository.findByCategory(category, pageable), page);
    }

    public String deleteArticle(long id) {
        Article article = articleRepository.findById(id);
        if (article != null) {
            String details = article.toString();
            articleRepository.deleteById(id);
            return details;
        }
        return null;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.readAllByOrderByNameAsc();
    }

    public void addArticle(Article article) {
        articleRepository.insertArticle(
                article.getBrand(),
                article.getDescription(),
                article.getName(),
                article.getCategory().getId(),
                article.getPrice()
        );
    }

    public Article getArticleById(long id) {
        return articleRepository.findById(id);
    }

    public void updateArticle(Article article) {
        articleRepository.updateArticle(
                article.getDescription(),
                article.getBrand(),
                article.getName(),
                article.getPrice(),
                article.getId()
        );
    }


}

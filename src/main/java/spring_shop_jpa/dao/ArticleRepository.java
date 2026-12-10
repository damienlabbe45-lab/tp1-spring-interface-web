package spring_shop_jpa.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import spring_shop_jpa.entities.Article;
import spring_shop_jpa.entities.Category;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    List<Article> findByBrand(String brand);

    List<Article> findByCategory(Category category);

    List<Article> findByCategoryAndBrand(Category category, String brand);

    List<Article> findByBrandContains(String brand);

    List<Article> findByCategoryNameContains(String category);

    List<Article> findByCategoryNameAndBrandContains(String category, String brand);

    List<Article> findByPrice(Double price);

    List<Article> findByPriceGreaterThan(Double price);

    List<Article> findByPriceLessThan(Double price);

    List<Article> findByBrandAndPrice(String brand, Double price);

    List<Article> findByCategoryAndPrice(Category category, Double price);

    List<Article> findByBrandAndPriceGreaterThan(String brand, Double price);

    Page<Article> findByCategory(Category category, Pageable pageable);

    Article findById(long id);

    Article findFirstByBrand(String brand);

    @Query("SELECT a FROM Article a WHERE a.category = :category " +
            "AND (a.brand LIKE %:value% OR a.description LIKE %:value%)")
    Page<Article> findByCategoryAndBrandOrDescription(@Param("category") Category category,
                                                      @Param("value") String value,
                                                      Pageable pageable);

    List<Article> findAll();

    @Query("SELECT a FROM Article a")
    List<Article> getAll();

    @Query("SELECT a FROM Article a WHERE a.brand like %:value% OR a.description like %:value%")
    List<Article> findByBrandContainsOrDescriptionContains(@Param("value") String value);

    @Query("SELECT a FROM Article a WHERE a.brand LIKE %:value% OR a.description LIKE %:value%")
    Page<Article> findByBrandContainsOrDescriptionContains(@Param("value") String value, Pageable pageable);

    @Transactional
    @Modifying
    void deleteById(long id);

    @Modifying
    @Transactional
    @Query("UPDATE Article a set a.description = :description ," +
            " a.brand = :brand ," +
            " a.name = :name," +
            " a.price = :price " +
            "WHERE a.id = :id")
    void updateArticle(@Param("description") String description,
                       @Param("brand") String brand,
                       @Param("name") String name,
                       @Param("price") Double price,
                       @Param("id") long id);
    @Modifying
    @Transactional
    @Query(nativeQuery = true ,
            value = "INSERT IGNORE INTO article(brand, description, name, category_id, price) " +
                    "Values(:brand, :description, :name, :category, :price)")
    void insertArticle(@Param("brand") String brand,
                       @Param("description") String description,
                       @Param("name") String name,
                       @Param("category") long categoryId,
                       @Param("price") double price);

    @Query(nativeQuery = true, value = "SELECT id FROM article WHERE name = :name LIMIT 1")
    Long findArticleIdByName(@Param("name") String article);
}

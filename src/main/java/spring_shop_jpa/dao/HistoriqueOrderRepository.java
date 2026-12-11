package spring_shop_jpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import spring_shop_jpa.entities.HistoriqueOrder;

import java.time.LocalDateTime;
import java.util.List;

public interface HistoriqueOrderRepository extends JpaRepository<HistoriqueOrder, Long> {

    List<HistoriqueOrder> findByOrderId(Long orderId);

    List<HistoriqueOrder> findByUserIdOrderByOrderedAtDesc(Long userId);

    List<HistoriqueOrder> findByArticleId(Long articleId);

    List<HistoriqueOrder> findByOrderedAtBetween(LocalDateTime start, LocalDateTime end);

    @Query(nativeQuery = true,
            value = "SELECT COALESCE(SUM(line_total), 0) " +
                    "FROM historique_order " +
                    "WHERE order_id = :orderId")
    Double calculateOrderTotal(@Param("orderId") Long orderId);

    @Query(nativeQuery = true,
            value = "SELECT COALESCE(SUM(line_total), 0) " +
                    "FROM historique_order " +
                    "WHERE user_id = :userId")
    Double calculateTotalSpentByUser(@Param("userId") Long userId);

    @Query(nativeQuery = true,
            value = "SELECT COALESCE(SUM(quantity), 0) " +
                    "FROM historique_order " +
                    "WHERE order_id = :orderId")
    Integer countArticlesInOrder(@Param("orderId") Long orderId);

    @Query(nativeQuery = true,
            value = "SELECT article_id, " +
                    "article_name, " +
                    "SUM(quantity) AS total_quantity, " +
                    "SUM(line_total) AS total_amount " +
                    "FROM historique_order " +
                    "WHERE user_id = :userId " +
                    "GROUP BY article_id, article_name " +
                    "ORDER BY total_quantity DESC")
    List<Object[]> getTopArticlesByUser(@Param("userId") Long userId);
}

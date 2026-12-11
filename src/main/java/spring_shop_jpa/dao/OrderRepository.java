package spring_shop_jpa.dao;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import spring_shop_jpa.entities.Order;
import spring_shop_jpa.entities.User;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);

    List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);

    List<Order> findByStatus(String status);

    List<Order> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);

    @Modifying
    @Transactional
    @Query(nativeQuery = true,
            value = "INSERT INTO orders(user_id, created_at, status) " +
                    "VALUES(:userId, NOW(), :status)")
    void insertOrder(@Param("userId") Long userId, @Param("status") String status);

    @Modifying
    @Transactional
    @Query(nativeQuery = true,
            value = "UPDATE orders SET status = :status WHERE id = :orderId")
    int updateOrderStatus(@Param("orderId") Long orderId, @Param("status") String status);

    @Query(nativeQuery = true,
            value = "SELECT COUNT(*) FROM orders WHERE user_id = :userId")
    Long countOrdersByUserId(@Param("userId") Long userId);

    @Query(nativeQuery = true,
            value = "SELECT COALESCE(SUM(ci.quantity * a.price), 0) " +
                    "FROM cart c " +
                    "JOIN cart_item ci ON ci.cart_id = c.id " +
                    "JOIN article a ON a.id = ci.article_id " +
                    "WHERE c.user_id = :userId")
    Double calculateOrderAmountFromCurrentCart(@Param("userId") Long userId);
}

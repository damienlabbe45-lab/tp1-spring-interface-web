package spring_shop_jpa.dao;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import spring_shop_jpa.entities.Cart;
import spring_shop_jpa.entities.User;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {

    Optional<Cart> findByUser(User user);

    Optional<Cart> findByUserId(Long userId);

    @Query(nativeQuery = true, value = "SELECT id FROM cart WHERE user_id = :userId LIMIT 1")
    Long findCartIdByUserId(@Param("userId") Long userId);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "INSERT IGNORE INTO cart(user_id) VALUES(:userId)")
    void createCartIfNotExists(@Param("userId") Long userId);

    @Query(nativeQuery = true,
            value = "SELECT COALESCE(SUM(ci.quantity * a.price), 0) " +
                    "FROM cart c " +
                    "JOIN cart_item ci ON ci.cart_id = c.id " +
                    "JOIN article a ON a.id = ci.article_id " +
                    "WHERE c.user_id = :userId")
    Double calculateCartTotalByUserId(@Param("userId") Long userId);

    @Query(nativeQuery = true,
            value = "SELECT COALESCE(SUM(ci.quantity), 0) " +
                    "FROM cart c " +
                    "JOIN cart_item ci ON ci.cart_id = c.id " +
                    "WHERE c.user_id = :userId")
    Integer countTotalItemsInCartByUserId(@Param("userId") Long userId);
}

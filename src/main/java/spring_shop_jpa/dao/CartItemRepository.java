package spring_shop_jpa.dao;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import spring_shop_jpa.entities.Article;
import spring_shop_jpa.entities.Cart;
import spring_shop_jpa.entities.CartItem;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    List<CartItem> findByCart(Cart cart);

    List<CartItem> findByCartId(Long cartId);

    Optional<CartItem> findByCartIdAndArticleId(Long cartId, Long articleId);

    List<CartItem> findByArticle(Article article);

    @Query(nativeQuery = true,
            value = "SELECT ci.quantity * a.price " +
                    "FROM cart_item ci " +
                    "JOIN article a ON a.id = ci.article_id " +
                    "WHERE ci.id = :cartItemId")
    Double calculateLineSubtotal(@Param("cartItemId") Long cartItemId);

    @Query(nativeQuery = true,
            value = "SELECT ci.id AS item_id, " +
                    "a.id AS article_id, " +
                    "a.name AS article_name, " +
                    "a.price AS unit_price, " +
                    "ci.quantity AS quantity, " +
                    "(ci.quantity * a.price) AS subtotal " +
                    "FROM cart_item ci " +
                    "JOIN article a ON a.id = ci.article_id " +
                    "WHERE ci.cart_id = :cartId")
    List<Object[]> getCartLinesWithSubtotal(@Param("cartId") Long cartId);

    @Modifying
    @Transactional
    @Query(nativeQuery = true,
            value = "UPDATE cart_item SET quantity = :quantity WHERE id = :cartItemId")
    void updateQuantity(@Param("cartItemId") Long cartItemId, @Param("quantity") int quantity);

    @Modifying
    @Transactional
    @Query(nativeQuery = true,
            value = "UPDATE cart_item SET quantity = quantity + :delta " +
                    "WHERE cart_id = :cartId AND article_id = :articleId")
    int incrementQuantity(@Param("cartId") Long cartId,
                          @Param("articleId") Long articleId,
                          @Param("delta") int delta);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "DELETE FROM cart_item WHERE cart_id = :cartId")
    void clearCart(@Param("cartId") Long cartId);
}
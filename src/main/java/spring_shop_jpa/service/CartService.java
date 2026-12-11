package spring_shop_jpa.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import spring_shop_jpa.dao.ArticleRepository;
import spring_shop_jpa.dao.CartItemRepository;
import spring_shop_jpa.dao.CartRepository;
import spring_shop_jpa.dao.UserRepository;
import spring_shop_jpa.entities.Article;
import spring_shop_jpa.entities.Cart;
import spring_shop_jpa.entities.CartItem;
import spring_shop_jpa.entities.User;

import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ArticleRepository articleRepository;

    public CartService(CartRepository cartRepository,
                       CartItemRepository cartItemRepository,
                       UserRepository userRepository,
                       ArticleRepository articleRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.userRepository = userRepository;
        this.articleRepository = articleRepository;
    }

    @Transactional
    public Cart getOrCreateCart(Long userId) {
        return cartRepository.findByUserId(userId).orElseGet(() -> {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable : " + userId));
            Cart cart = new Cart(user);
            return cartRepository.save(cart);
        });
    }

    @Transactional
    public void addArticleToCart(Long userId, Long articleId, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("La quantité doit être supérieure ou égale à 1");
        }
        Cart cart = getOrCreateCart(userId);
        Article article = articleRepository.findById(articleId)
                .orElseThrow(() -> new IllegalArgumentException("Article introuvable : " + articleId));

        cartItemRepository.findByCartIdAndArticleId(cart.getId(), article.getId())
                .map(existing -> {
                    existing.setQuantity(existing.getQuantity() + quantity);
                    return cartItemRepository.save(existing);
                })
                .orElseGet(() -> cartItemRepository.save(new CartItem(cart, article, quantity)));
    }

    public List<Object[]> getLinesWithSubtotal(Long userId) {
        Cart cart = getOrCreateCart(userId);
        return cartItemRepository.getCartLinesWithSubtotal(cart.getId());
    }

    public Double getLineSubtotal(Long cartItemId) {
        return cartItemRepository.calculateLineSubtotal(cartItemId);
    }

    public Double getCartTotal(Long userId) {
        return cartRepository.calculateCartTotalByUserId(userId);
    }

    public Integer getItemCount(Long userId) {
        return cartRepository.countTotalItemsInCartByUserId(userId);
    }

    @Transactional
    public void updateItemQuantity(Long cartItemId, int quantity) {
        if (quantity < 1) {
            cartItemRepository.deleteById(cartItemId);
            return;
        }
        cartItemRepository.updateQuantity(cartItemId, quantity);
    }

    @Transactional
    public void removeItem(Long cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }

    @Transactional
    public void clearCart(Long userId) {
        Long cartId = cartRepository.findCartIdByUserId(userId);
        if (cartId != null) {
            cartItemRepository.clearCart(cartId);
        }
    }
}

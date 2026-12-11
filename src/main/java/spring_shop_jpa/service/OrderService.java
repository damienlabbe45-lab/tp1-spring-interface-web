package spring_shop_jpa.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import spring_shop_jpa.dao.CartItemRepository;
import spring_shop_jpa.dao.CartRepository;
import spring_shop_jpa.dao.HistoriqueOrderRepository;
import spring_shop_jpa.dao.OrderRepository;
import spring_shop_jpa.dao.UserRepository;
import spring_shop_jpa.entities.Cart;
import spring_shop_jpa.entities.HistoriqueOrder;
import spring_shop_jpa.entities.Order;
import spring_shop_jpa.entities.User;
import utils.PaginatorApp;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final HistoriqueOrderRepository historiqueOrderRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public OrderService(OrderRepository orderRepository,
                        HistoriqueOrderRepository historiqueOrderRepository,
                        CartRepository cartRepository,
                        CartItemRepository cartItemRepository,
                        UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.historiqueOrderRepository = historiqueOrderRepository;
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Order createOrder(Long userId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalStateException("Aucun panier trouvé pour l'utilisateur " + userId));
        if (cartItemRepository.findByCartId(cart.getId()).isEmpty()) {
            throw new IllegalStateException("Impossible de créer une commande avec un panier vide");
        }
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable : " + userId));

        Order order = new Order(user);
        order.setStatus("PENDING");
        return orderRepository.save(order);
    }

    @Transactional
    public Order validateOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Commande introuvable : " + orderId));

        order.setStatus("VALIDATED");
        Order saved = orderRepository.saveAndFlush(order);

        // Déclenche la relecture fraîche après le trigger SQL qui peuple historique_order et vide cart_item
        entityManager.clear();

        return orderRepository.findById(saved.getId()).orElse(saved);
    }

    @Transactional
    public void updateStatus(Long orderId, String status) {
        int updated = orderRepository.updateOrderStatus(orderId, status);
        if (updated == 0) {
            throw new IllegalArgumentException("Commande introuvable : " + orderId);
        }
        entityManager.clear();
    }

    public List<Order> getUserOrders(Long userId) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public Page<HistoriqueOrder> getUserHistoryByPage(Long userId, int page, int size) {
        PaginatorApp paginator = new PaginatorApp(page, 0, size);
        return paginator.navigate(
                pageable -> historiqueOrderRepository.findAll(pageable),
                page
        );
    }

    public List<HistoriqueOrder> getOrderHistoryLines(Long orderId) {
        return historiqueOrderRepository.findByOrderId(orderId);
    }

    public List<HistoriqueOrder> getUserHistory(Long userId) {
        return historiqueOrderRepository.findByUserIdOrderByOrderedAtDesc(userId);
    }

    public Double getOrderTotal(Long orderId) {
        return historiqueOrderRepository.calculateOrderTotal(orderId);
    }

    public Double getUserTotalSpent(Long userId) {
        return historiqueOrderRepository.calculateTotalSpentByUser(userId);
    }
}

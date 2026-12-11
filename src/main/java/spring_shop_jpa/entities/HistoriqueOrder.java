package spring_shop_jpa.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "historique_order")
public class HistoriqueOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "article_id", nullable = false)
    private Long articleId;

    @Column(name = "article_name", nullable = false, length = 100)
    private String articleName;

    @Column(name = "article_brand", nullable = false, length = 100)
    private String articleBrand;

    @Column(name = "price_at_order", nullable = false)
    private double priceAtOrder;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    @Column(name = "line_total", nullable = false)
    private double lineTotal;

    @Column(name = "ordered_at", nullable = false)
    private LocalDateTime orderedAt;

    public HistoriqueOrder() {
    }

    public HistoriqueOrder(Long orderId,
                           Long userId,
                           Long articleId,
                           String articleName,
                           String articleBrand,
                           double priceAtOrder,
                           int quantity,
                           double lineTotal,
                           LocalDateTime orderedAt) {
        this.orderId = orderId;
        this.userId = userId;
        this.articleId = articleId;
        this.articleName = articleName;
        this.articleBrand = articleBrand;
        this.priceAtOrder = priceAtOrder;
        this.quantity = quantity;
        this.lineTotal = lineTotal;
        this.orderedAt = orderedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getArticleId() {
        return articleId;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }

    public String getArticleName() {
        return articleName;
    }

    public void setArticleName(String articleName) {
        this.articleName = articleName;
    }

    public String getArticleBrand() {
        return articleBrand;
    }

    public void setArticleBrand(String articleBrand) {
        this.articleBrand = articleBrand;
    }

    public double getPriceAtOrder() {
        return priceAtOrder;
    }

    public void setPriceAtOrder(double priceAtOrder) {
        this.priceAtOrder = priceAtOrder;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(double lineTotal) {
        this.lineTotal = lineTotal;
    }

    public LocalDateTime getOrderedAt() {
        return orderedAt;
    }

    public void setOrderedAt(LocalDateTime orderedAt) {
        this.orderedAt = orderedAt;
    }
}

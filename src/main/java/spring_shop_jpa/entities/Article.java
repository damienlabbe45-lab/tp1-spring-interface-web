package spring_shop_jpa.entities;
import jakarta.persistence.*;

@Entity
@Table(name = "article",
        uniqueConstraints = {
        @UniqueConstraint(name = "uniquearticle", columnNames = {"name", "brand", "category_id"})
        }
)
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String brand;

    @Column(nullable = false)
    private double price;

    private String description;

    @ManyToOne
    private Category category;

    public Article() {
    }
    public Article(String name, String brand, double price, Category category, String description) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.category = category;
        this.description = description;
    }

    public Article(String name, String brand, double price, Category category) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getDescription() {
        return description;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Article{" +
                "id=" + id +
                ", name=" + name + '\'' +
                ", brand=" + brand + '\'' +
                ", price=" + price + '\'' +
                ", category=" + category + '\'' +
                ", description=" + description + '\'' +
                '}';
    }
}

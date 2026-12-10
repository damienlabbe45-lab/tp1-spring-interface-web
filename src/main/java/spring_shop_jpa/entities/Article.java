package spring_shop_jpa.entities;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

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

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "La marque est obligatoire")
    @Size(max = 100, message = "La marque ne doit pas dépasser 100 caractères")
    private String brand;

    @DecimalMin(value = "0.01", message = "Le prix doit être supérieur à 0")
    @Column(nullable = false)
    private double price;

    @Size(max = 255, message = "La description ne doit pas dépasser 255 caractères")
    private String description;

    @NotNull(message = "La catégorie est obligatoire")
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

    public void setId(Long id) {this.id = id;}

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

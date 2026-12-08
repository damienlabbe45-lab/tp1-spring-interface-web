package spring_shop_jpa.entities;

import jakarta.persistence.*;

import java.util.Collection;

@Entity
public class Category {
    @Column(unique = true, nullable = false)
    private String name;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @OneToMany(mappedBy = "category")
    private Collection<Article> articles;

    public Category(String name) {
        this.name = name;
    }

    public Category() {
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return " [Category numéro " + id +"; '" + name + ']';
    }
}

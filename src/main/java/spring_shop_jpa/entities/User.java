package spring_shop_jpa.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


// user email: damien.labbe@fms-ea.com
// mdp: Y@NnZerfhu%#9_UhGRf56à0
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(max = 500, message = "Le prénom ne doit pas dépasser 500 caractères")
    @Column(nullable = false, length = 500)
    private String firstName;

    @NotBlank(message = "Le nom de famille est obligatoire")
    @Size(max = 500, message = "Le nom de famille ne doit pas dépasser 500 caractères")
    @Column(nullable = false, length = 500)
    private String lastName;

    @NotBlank(message = "Le mot de passe est obligatoire")
    @Size(min = 12, max = 450, message = "Le mot de passe doit contenir entre 12 et 450 caractères")
    @Pattern(
            regexp = "^(?=(?:.*[A-Z]){4,}).+$",
            message = "Le mot de passe doit contenir au moins 4 majuscules"
    )
    @Pattern(
            regexp = "^(?=.*[a-z]).+$",
            message = "Le mot de passe doit contenir au moins 1 minuscule"
    )
    @Pattern(
            regexp = "^(?=(?:.*\\d){4,}).+$",
            message = "Le mot de passe doit contenir au moins 4 chiffres"
    )
    @Pattern(
            regexp = "^(?=(?:.*[!@#$%^&*()_+\\-=\\[\\]{};':\"|,.<>/?~]){3,}).+$",
            message = "Le mot de passe doit contenir au moins 3 caractères spéciaux (!@#$%^&*()_+-=[]{};':\"|,.<>/?~)"
    )
    @Pattern(
            regexp = "^(?=.*[àâäéèêëîïôöùûüçÀÂÄÉÈÊËÎÏÔÖÙÛÜÇ]).+$",
            message = "Le mot de passe doit contenir au moins 1 caractère accentué"
    )
    @Column(nullable = false, length = 2000)
    private String password;

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "L'email n'est pas valide")
    @Column(nullable = false, unique = true, length = 200)
    private String email;

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User() {}

    public User(String firstName, String lastName, String password, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.password = password;
        this.email = email;
    }
}

package spring_shop_jpa.service;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.security.crypto.scrypt.SCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import spring_shop_jpa.dao.UserRepository;
import spring_shop_jpa.entities.User;
import utils.PaginatorApp;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final SCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = SCryptPasswordEncoder.defaultsForSpringSecurity_v5_8();
    }

    @Transactional
    public void register(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Un compte existe déjà avec cet email.");
        }
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        userRepository.insertUser(
                user.getFirstName(),
                user.getLastName(),
                encodedPassword,
                user.getEmail()
        );
    }

    public boolean login(String email, String rawPassword) {
        return userRepository.findByEmail(email)
                .map(u -> passwordEncoder.matches(rawPassword, u.getPassword()))
                .orElse(false);
    }

    public Page<User> getUsersByPage(int page, int size) {
        PaginatorApp paginator = new PaginatorApp(page, 0, size);
        return paginator.navigate(pageable -> userRepository.findAll(pageable), page);
    }

    @Transactional
    public void updateProfile(Long userId, String firstName, String lastName) {
        int updated = userRepository.updateProfile(userId, firstName, lastName);
        if (updated == 0) {
            throw new IllegalArgumentException("Utilisateur introuvable : " + userId);
        }
    }

    @Transactional
    public void changePassword(Long userId, String newValidatedRawPassword) {
        String encoded = passwordEncoder.encode(newValidatedRawPassword);
        int updated = userRepository.updatePassword(userId, encoded);
        if (updated == 0) {
            throw new IllegalArgumentException("Utilisateur introuvable : " + userId);
        }
    }

    public User authenticate(String email, String rawPassword) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user != null && passwordEncoder.matches(rawPassword, user.getPassword())) {
            return user;
        }
        return null;
    }
}

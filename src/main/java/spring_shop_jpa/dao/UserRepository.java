package spring_shop_jpa.dao;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import spring_shop_jpa.entities.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByEmailAndPassword(String email, String password);

    List<User> findByLastNameContainingIgnoreCase(String lastName);

    @Query(nativeQuery = true,
            value = "SELECT id FROM user WHERE email = :email LIMIT 1")
    Long findUserIdByEmail(@Param("email") String email);

    @Modifying
    @Transactional
    @Query(nativeQuery = true,
            value = "INSERT IGNORE INTO user(first_name, last_name, password, email) " +
                    "VALUES(:firstName, :lastName, :encodedPassword, :email)")
    void insertUser(@Param("firstName") String firstName,
                    @Param("lastName") String lastName,
                    @Param("encodedPassword") String encodedPassword,
                    @Param("email") String email);

    @Modifying
    @Transactional
    @Query(nativeQuery = true,
            value = "UPDATE user SET password = :encodedPassword WHERE id = :userId")
    int updatePassword(@Param("userId") Long userId,
                       @Param("encodedPassword") String encodedPassword);

    @Modifying
    @Transactional
    @Query(nativeQuery = true,
            value = "UPDATE user SET first_name = :firstName, last_name = :lastName " +
                    "WHERE id = :userId")
    int updateProfile(@Param("userId") Long userId,
                      @Param("firstName") String firstName,
                      @Param("lastName") String lastName);
}

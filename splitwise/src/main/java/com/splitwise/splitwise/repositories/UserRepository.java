package com.splitwise.splitwise.repositories;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.data.jpa.repository.JpaRepository;
import com.splitwise.splitwise.entites.User;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User,String>{
    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);

    List<User> findByEmailIn(@NotEmpty List<@NotBlank String> strings);
}

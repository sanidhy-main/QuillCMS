package com.sanidhy.quillcms.repository;

import com.sanidhy.quillcms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByFollowingSetContaining(User user);
    List<User> findByBlockedSetContaining(User user);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    Optional<User> findByUsername(String username);
}

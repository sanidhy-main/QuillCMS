package com.sanidhy.quillcms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.sanidhy.quillcms.entity.Post;
import com.sanidhy.quillcms.entity.User;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByLikesContaining(User user);
    List<Post> findByUser_Id(long id);
}

package com.daryaban.maritime.blog.repository;

import com.daryaban.maritime.blog.model.BlogPost;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogPostRepository extends JpaRepository<BlogPost, Long> {
    List<BlogPost> findAllByOrderByCreatedAtDesc();
    Optional<BlogPost> findBySlug(String slug);
    boolean existsBySlug(String slug);
}

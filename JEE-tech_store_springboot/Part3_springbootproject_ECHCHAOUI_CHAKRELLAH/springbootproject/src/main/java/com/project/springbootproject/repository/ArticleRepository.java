package com.project.springbootproject.repository;

import com.project.springbootproject.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    List<Article> findByDescriptionContainingIgnoreCase(String description);
}

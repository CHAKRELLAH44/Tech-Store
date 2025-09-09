package com.project.springbootproject;

import com.project.springbootproject.entity.Article;
import com.project.springbootproject.entity.User;
import com.project.springbootproject.repository.ArticleRepository;
import com.project.springbootproject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class SpringbootprojectApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootprojectApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository, ArticleRepository articleRepository, PasswordEncoder passwordEncoder) {
        return args -> {

            if (userRepository.findByUsername("admin") == null) {
                String encodedPassword = passwordEncoder.encode("admin123");
                User user = new User("admin", encodedPassword);
                userRepository.save(user);
                System.out.println("Created user: admin / password: admin123");
            }


            if (articleRepository.count() == 0) {
                articleRepository.save(new Article("Stylo", 2.5, 100));
                articleRepository.save(new Article("Cahier", 5.0, 200));
                articleRepository.save(new Article("Clé USB", 15.0, 50));
                System.out.println("Articles initialized");
            }
        };
    }
}

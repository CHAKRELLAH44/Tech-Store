package com.project.springbootproject.controller;

import com.project.springbootproject.entity.Article;
import com.project.springbootproject.services.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/articles")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @GetMapping
    public String listArticles(Model model) {
        model.addAttribute("articles", articleService.findAll());
        return "articles";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("article", new Article());
        return "article_form";
    }

    @PostMapping("/save")
    public String saveArticle(@ModelAttribute Article article) {
        articleService.save(article);
        return "redirect:/articles";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Article article = articleService.findById(id).orElseThrow();
        model.addAttribute("article", article);
        return "article_form";
    }

    @GetMapping("/delete/{id}")
    public String deleteArticle(@PathVariable Long id) {
        articleService.deleteById(id);
        return "redirect:/articles";
    }

    @GetMapping("/search")
    public String searchArticles(@RequestParam String description, Model model) {
        model.addAttribute("articles", articleService.searchByDescription(description));
        return "articles";
    }
}

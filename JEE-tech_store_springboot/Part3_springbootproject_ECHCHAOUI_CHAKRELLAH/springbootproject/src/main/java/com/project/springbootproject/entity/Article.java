package com.project.springbootproject.entity;


import jakarta.persistence.*;

@Entity
public class Article {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private double prix;
    private int quantiteStock;

    // Constructors, getters, setters
    public Article() {}
    public Article(String description, double prix, int quantiteStock) {
        this.description = description;
        this.prix = prix;
        this.quantiteStock = quantiteStock;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }
    public int getQuantiteStock() { return quantiteStock; }
    public void setQuantiteStock(int quantiteStock) { this.quantiteStock = quantiteStock; }
}

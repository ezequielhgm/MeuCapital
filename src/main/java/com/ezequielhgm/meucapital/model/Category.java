package com.ezequielhgm.meucapital.model;

public class Category {
    private Long id;
    private String name;
    private CategoryType type;
    private String color;

    public Category(String name, CategoryType type) {
        setName(name);
        this.type = type == null ? CategoryType.EXPENSE : type;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nome da categoria é obrigatório!");
        }
        
        this.name = name.trim();
    }
    
    public CategoryType getType() {
        return type;
    }

    public void setType(CategoryType type) {
        this.type = type;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}

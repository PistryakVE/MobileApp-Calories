package com.example.calories;

public class Product {
    private int id;
    private String name;
    private int gramm;
    private int kkal;
    private int protein;
    private int fat;
    private int carbohydrates;

    public Product(int id, String name, int gramm, int kkal, int protein, int fat, int carbohydrates) {
        this.id = id;
        this.name = name;
        this.gramm = gramm;
        this.kkal = kkal;
        this.protein = protein;
        this.fat = fat;
        this.carbohydrates = carbohydrates;
    }

    // Геттеры
    public int getId() { return id; }

    public String getName() { return name; }

    public int getGramm() { return gramm; }

    public int getCalories() { return kkal; }

    public int getProtein() { return protein; }

    public int getFat() { return fat; }

    public int getCarbs() { return carbohydrates; }

    // Сеттеры
    public void setId(int id) { this.id = id; }

    public void setName(String name) { this.name = name; }

    public void setGramm(int gramm) { this.gramm = gramm; }

    public void setKkal(int kkal) { this.kkal = kkal; }

    public void setProtein(int protein) { this.protein = protein; }

    public void setFat(int fat) { this.fat = fat; }

    public void setCarbohydrates(int carbohydrates) { this.carbohydrates = carbohydrates; }

    // Дополнительный метод
    public String getDetails() {
        return gramm + "г • " + kkal + " ккал • Б: " + protein + "г Ж: " + fat + "г У: " + carbohydrates + "г";
    }
}

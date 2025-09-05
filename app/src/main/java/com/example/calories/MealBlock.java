package com.example.calories;

public class MealBlock {
    private long id;
    private String title;

    public MealBlock(long id, String title) {
        this.id = id;
        this.title = title;
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
}

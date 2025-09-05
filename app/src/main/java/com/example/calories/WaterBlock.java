package com.example.calories;

public class WaterBlock {
    private long id;
    private String time;
    private int ml;

    public WaterBlock(long id, String time,int ml) {
        this.id = id;
        this.time = time;
        this.ml = ml;
    }

    public long getId() { return id; }
    public String getTime() { return time; }
    public int getMl() { return ml; }
}

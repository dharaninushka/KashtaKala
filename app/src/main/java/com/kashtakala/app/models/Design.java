package com.kashtakala.app.models;

public class Design {
    private int id;
    private String name;
    private String category;
    private int imageResId;
    private boolean isFavourite;

    public Design(int id, String name, String category, int imageResId) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.imageResId = imageResId;
        this.isFavourite = false;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getImageResId() { return imageResId; }
    public boolean isFavourite() { return isFavourite; }
    public void setFavourite(boolean favourite) { isFavourite = favourite; }
}

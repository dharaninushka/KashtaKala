package com.kashtakala.app.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "quotes")
public class Quote {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String customerName;
    private String furnitureType;
    private String woodType;
    private double length;
    private double width;
    private double height;
    private double surfaceArea;
    private int boardCount;
    private double materialCost;
    private double labourCost;
    private double profitPercent;
    private double totalCost;
    private String notes;
    private long timestamp;

    // Constructor
    public Quote(String customerName, String furnitureType, String woodType,
                 double length, double width, double height,
                 double surfaceArea, int boardCount,
                 double materialCost, double labourCost,
                 double profitPercent, double totalCost,
                 String notes, long timestamp) {
        this.customerName = customerName;
        this.furnitureType = furnitureType;
        this.woodType = woodType;
        this.length = length;
        this.width = width;
        this.height = height;
        this.surfaceArea = surfaceArea;
        this.boardCount = boardCount;
        this.materialCost = materialCost;
        this.labourCost = labourCost;
        this.profitPercent = profitPercent;
        this.totalCost = totalCost;
        this.notes = notes;
        this.timestamp = timestamp;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCustomerName() { return customerName; }
    public String getFurnitureType() { return furnitureType; }
    public String getWoodType() { return woodType; }
    public double getLength() { return length; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public double getSurfaceArea() { return surfaceArea; }
    public int getBoardCount() { return boardCount; }
    public double getMaterialCost() { return materialCost; }
    public double getLabourCost() { return labourCost; }
    public double getProfitPercent() { return profitPercent; }
    public double getTotalCost() { return totalCost; }
    public String getNotes() { return notes; }
    public long getTimestamp() { return timestamp; }
}

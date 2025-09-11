package com.solvd.model;

public class CargoItem {
    private int itemId;
    private String description;
    private double weight;
    private double value;

    public CargoItem() {}

    public CargoItem(int itemId, String description, double weight, double value) {
        this.itemId = itemId;
        this.description = description;
        this.weight = weight;
        this.value = value;
    }

    public int getItemId() { return itemId; }

    public void setItemId(int itemId) { this.itemId = itemId; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public double getWeight() { return weight; }

    public void setWeight(double weight) { this.weight = weight; }

    public double getValue() { return value; }

    public void setValue(double value) { this.value = value; }

    @Override
    public String toString() {
        return String.format("CargoItem{id=%d, description='%s', weight=%.2f, value=%.2f}",
                itemId, description, weight, value);
    }
}

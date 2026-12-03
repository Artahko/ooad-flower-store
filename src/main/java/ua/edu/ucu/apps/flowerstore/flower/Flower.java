package ua.edu.ucu.apps.flowerstore.flower;

import java.util.Objects;

/** A single flower: sepal length, colour, price and type. */
public class Flower {
    private double sepalLength;
    private FlowerColor color;
    private double price;
    private final FlowerType flowerType;

    public Flower() {
        this(FlowerType.ROSE);
    }

    public Flower(FlowerType flowerType) {
        this.flowerType = Objects.requireNonNull(flowerType, "flowerType");
    }

    /** Copy constructor. */
    public Flower(Flower other) {
        Objects.requireNonNull(other, "other");
        this.sepalLength = other.sepalLength;
        this.color = other.color;
        this.price = other.price;
        this.flowerType = other.flowerType;
    }

    public double getSepalLength() {
        return sepalLength;
    }

    public void setSepalLength(double sepalLength) {
        if (sepalLength < 0) {
            throw new IllegalArgumentException("Sepal length cannot be negative");
        }
        this.sepalLength = sepalLength;
    }

    public String getColor() {
        return color == null ? null : color.toString();
    }

    /** The colour as an enum value, for comparisons. */
    public FlowerColor getFlowerColor() {
        return color;
    }

    public void setColor(FlowerColor color) {
        if (color == null) {
            throw new IllegalArgumentException("Color cannot be null");
        }
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    public FlowerType getFlowerType() {
        return flowerType;
    }
}

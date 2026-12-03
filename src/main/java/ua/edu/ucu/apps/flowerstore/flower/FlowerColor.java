package ua.edu.ucu.apps.flowerstore.flower;

/**
 * Flower colours with their hex codes. An enum lets only valid colours in, unlike a free-form String.
 */
public enum FlowerColor {
    RED("#FF0000"), BLUE("#0000FF"), WHITE("#FFFFFF"), YELLOW("#FFFF00");

    private final String hexCode;

    FlowerColor(String hexCode) {
        this.hexCode = hexCode;
    }

    @Override
    public String toString() {
        return hexCode;
    }
}

package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/**
 * Base decorator: keeps the wrapped item and forwards to it. Each concrete decorator only says
 * what it adds (its own price and description).
 */
public abstract class ItemDecorator implements Item {
    private final Item item;

    protected ItemDecorator(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        this.item = item;
    }

    protected Item getItem() {
        return item;
    }

    /** The extra price this decoration adds. */
    protected abstract double extraPrice();

    /** The words this decoration adds to the description. */
    protected abstract String extraDescription();

    @Override
    public double getPrice() {
        return item.getPrice() + extraPrice();
    }

    @Override
    public String getDescription() {
        return item.getDescription() + ", " + extraDescription();
    }
}

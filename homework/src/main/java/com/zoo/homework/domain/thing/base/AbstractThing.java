package com.zoo.homework.domain.thing.base;
import com.zoo.homework.domain.IInventory;
import java.util.concurrent.atomic.AtomicInteger;


public abstract class AbstractThing implements IInventory {
    private static final AtomicInteger counter = new AtomicInteger(5000);

    protected final String name;
    protected final int inventoryNumber;

    public AbstractThing(String name) {
        this.name = name;
        this.inventoryNumber = counter.getAndIncrement();
    }

    @Override
    public int getInventoryNumber() {
        return inventoryNumber;
    }
    @Override
    public String getName() {
        return name;
    }
}

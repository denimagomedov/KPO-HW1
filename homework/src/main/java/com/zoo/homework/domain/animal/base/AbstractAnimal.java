package com.zoo.homework.domain.animal.base;

import com.zoo.homework.domain.IAlive;
import com.zoo.homework.domain.IInventory;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class AbstractAnimal implements IAlive, IInventory {
    private static final AtomicInteger counter = new AtomicInteger(1000);
    protected final String name;
    protected final int foodPerDay;
    protected final int inventoryNumber;
    protected boolean isHealthy = false;

    public AbstractAnimal(String name, int foodPerDay) {
        this.name = name;
        this.foodPerDay = foodPerDay;
        this.inventoryNumber = counter.getAndIncrement();
    }

    @Override
    public int getFoodPerDay() { return foodPerDay; }
    @Override
    public int getInventoryNumber() { return inventoryNumber; }
    @Override
    public String getName() { return name; }
    public boolean isHealthy() { return isHealthy; }
    public void setHealthy(boolean healthy) { isHealthy = healthy; }
}
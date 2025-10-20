package com.zoo.homework.domain.animal.base;

public abstract class AbstractHerbivore extends AbstractAnimal {
    protected final int kindness;

    public AbstractHerbivore(String name, int foodPerDay, int kindness) {
        super(name, foodPerDay);
        this.kindness = kindness;
    }
    public int getKindness() { return kindness; }
}
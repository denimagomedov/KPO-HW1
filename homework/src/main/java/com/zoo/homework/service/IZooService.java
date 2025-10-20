package com.zoo.homework.service;
import com.zoo.homework.domain.IInventory;
import com.zoo.homework.domain.animal.base.AbstractAnimal;
import com.zoo.homework.domain.animal.base.AbstractHerbivore;
import com.zoo.homework.domain.thing.base.AbstractThing;
import java.util.List;

public interface IZooService {
    void acceptAnimal(AbstractAnimal animal);
    void acceptThing(AbstractThing thing);
    List<IInventory> getInventoryList();
    int calculateTotalFoodNeeded();
    List<AbstractHerbivore> getPettingZooAnimals();
}
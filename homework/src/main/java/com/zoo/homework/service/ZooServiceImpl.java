package com.zoo.homework.service;
import com.zoo.homework.domain.IInventory;
import com.zoo.homework.domain.animal.base.AbstractAnimal;
import com.zoo.homework.domain.animal.base.AbstractHerbivore;
import com.zoo.homework.domain.thing.base.AbstractThing;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ZooServiceImpl implements IZooService {
    private final List<AbstractAnimal> animals = new ArrayList<>();
    private final List<AbstractThing> things = new ArrayList<>();
    private final IVeterinaryService veterinaryService;

    public ZooServiceImpl(IVeterinaryService veterinaryService) {
        this.veterinaryService = veterinaryService;
    }

    @Override
    public void acceptAnimal(AbstractAnimal animal) {
        System.out.println("--- Поступление нового животного: " + animal.getName() + " ---");
        if (veterinaryService.checkHealth(animal)) {
            animals.add(animal);
            System.out.println(animal.getName() + " принят(а) в зоопарк.");
        } else {
            System.out.println(animal.getName() + " не может быть принят(а) в зоопарк по состоянию здоровья.");
        }
        System.out.println("-------------------------------------------------");
    }

    @Override
    public void acceptThing(AbstractThing thing) {
        things.add(thing);
        System.out.println("Предмет '" + thing.getName() + "' поставлен на баланс.");
    }

    @Override
    public List<IInventory> getInventoryList() {
        List<IInventory> allItems = new ArrayList<>(animals);
        allItems.addAll(things);
        return allItems;
    }

    @Override
    public int calculateTotalFoodNeeded() {
        return animals.stream().mapToInt(AbstractAnimal::getFoodPerDay).sum();
    }

    @Override
    public List<AbstractHerbivore> getPettingZooAnimals() {
        return animals.stream()
                .filter(a -> a instanceof AbstractHerbivore && ((AbstractHerbivore) a).getKindness() > 5)
                .map(a -> (AbstractHerbivore) a)
                .collect(Collectors.toList());
    }
}
package com.zoo.homework.service;
import com.zoo.homework.domain.animal.Rabbit;
import com.zoo.homework.domain.animal.Tiger;
import com.zoo.homework.domain.animal.base.AbstractAnimal;
import com.zoo.homework.domain.animal.base.AbstractHerbivore;
import com.zoo.homework.domain.thing.Table;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ZooServiceImplTest {
    @Mock
    private IVeterinaryService veterinaryService;

    @InjectMocks
    private ZooServiceImpl zooService;

    @Test
    @DisplayName("Прием животного: должен добавить животное, если оно здорово")
    void acceptAnimal_shouldAddAnimal_whenAnimalIsHealthy() {
        Tiger tiger = new Tiger();
        when(veterinaryService.checkHealth(any(AbstractAnimal.class))).thenReturn(true);

        zooService.acceptAnimal(tiger);

        assertFalse(zooService.getInventoryList().isEmpty(), "Список инвентаря не должен быть пустым");
        assertEquals(1, zooService.getInventoryList().size());
        assertEquals("Тигр", zooService.getInventoryList().get(0).getName());
    }

    @Test
    @DisplayName("Прием животного: не должен добавлять животное, если оно больно")
    void acceptAnimal_shouldNotAddAnimal_whenAnimalIsUnhealthy() {
        Tiger tiger = new Tiger();
        when(veterinaryService.checkHealth(any(AbstractAnimal.class))).thenReturn(false);

        zooService.acceptAnimal(tiger);

        assertTrue(zooService.getInventoryList().isEmpty(), "Список инвентаря должен быть пустым");
    }

    @Test
    @DisplayName("Расчет еды: должен вернуть правильную сумму")
    void calculateTotalFoodNeeded_shouldReturnCorrectSum() {
        when(veterinaryService.checkHealth(any(AbstractAnimal.class))).thenReturn(true);
        zooService.acceptAnimal(new Tiger());   // 15 кг
        zooService.acceptAnimal(new Rabbit());  // 2 кг

        int totalFood = zooService.calculateTotalFoodNeeded();
        assertEquals(17, totalFood, "Сумма еды должна быть 15 + 2 = 17");
    }

    @Test
    @DisplayName("Расчет еды: должен вернуть 0, если нет животных")
    void calculateTotalFoodNeeded_shouldReturnZero_whenNoAnimals() {
        int totalFood = zooService.calculateTotalFoodNeeded();
        assertEquals(0, totalFood, "Сумма еды должна быть 0, если в зоопарке нет животных");
    }

    @Test
    @DisplayName("Контактный зоопарк: должен вернуть только добрых травоядных")
    void getPettingZooAnimals_shouldReturnOnlyKindHerbivores() {
        when(veterinaryService.checkHealth(any(AbstractAnimal.class))).thenReturn(true);
        Rabbit kindRabbit = new Rabbit();
        Tiger tiger = new Tiger();

        zooService.acceptAnimal(kindRabbit);
        zooService.acceptAnimal(tiger);

        List<AbstractHerbivore> pettingZooAnimals = zooService.getPettingZooAnimals();

        assertEquals(1, pettingZooAnimals.size(), "Должно быть только одно животное в контактном зоопарке");
        assertEquals("Кролик", pettingZooAnimals.get(0).getName());
    }

    @Test
    @DisplayName("Инвентаризация: должен вернуть список всех животных и вещей")
    void getInventoryList_shouldReturnAllAnimalsAndThings() {
        when(veterinaryService.checkHealth(any(AbstractAnimal.class))).thenReturn(true);
        zooService.acceptAnimal(new Rabbit());
        zooService.acceptThing(new Table());

        var inventoryList = zooService.getInventoryList();

        assertEquals(2, inventoryList.size(), "В списке должно быть 2 объекта");
        assertTrue(inventoryList.stream().anyMatch(item -> item.getName().equals("Кролик")));
        assertTrue(inventoryList.stream().anyMatch(item -> item.getName().equals("Стол")));
    }
}
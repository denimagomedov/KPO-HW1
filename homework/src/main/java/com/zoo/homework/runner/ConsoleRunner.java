package com.zoo.homework.runner;
import com.zoo.homework.domain.animal.Monkey;
import com.zoo.homework.domain.animal.Rabbit;
import com.zoo.homework.domain.animal.Tiger;
import com.zoo.homework.domain.animal.Wolf;
import com.zoo.homework.domain.thing.Computer;
import com.zoo.homework.domain.thing.Table;
import com.zoo.homework.service.IZooService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ConsoleRunner implements CommandLineRunner {

    private final IZooService zooService;

    public ConsoleRunner(IZooService zooService) {
        this.zooService = zooService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("====== Этап 1: Приемка животных и инвентаря ======\n");
        zooService.acceptAnimal(new Tiger());
        zooService.acceptAnimal(new Rabbit());
        zooService.acceptAnimal(new Wolf());
        zooService.acceptAnimal(new Monkey());
        zooService.acceptAnimal(new Rabbit());

        System.out.println();
        zooService.acceptThing(new Table());
        zooService.acceptThing(new Computer());

        System.out.println("\n====== Этап 2: Формирование отчетов ======\n");

        System.out.println("--- Отчет: Все на балансе зоопарка ---");
        zooService.getInventoryList().forEach(item ->
                System.out.printf("Наименование: %-15s | Инвентарный номер: %d%n", item.getName(), item.getInventoryNumber())
        );

        System.out.println("\n--- Отчет: Потребление еды ---");
        System.out.printf("Всего животным в зоопарке нужно %d кг еды в день.%n", zooService.calculateTotalFoodNeeded());

        System.out.println("\n--- Отчет: Кандидаты в контактный зоопарк ---");
        var pettingZooAnimals = zooService.getPettingZooAnimals();
        if (pettingZooAnimals.isEmpty()) {
            System.out.println("Животных для контактного зоопарка нет.");
        } else {
            pettingZooAnimals.forEach(animal ->
                    System.out.printf("%s (доброта: %d)%n", animal.getName(), animal.getKindness())
            );
        }
    }
}
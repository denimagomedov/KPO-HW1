package com.zoo.homework.service;
import com.zoo.homework.domain.animal.base.AbstractAnimal;
import org.springframework.stereotype.Service;
import java.util.Random;


@Service
public class VeterinaryServiceImpl implements IVeterinaryService {

    private final Random random = new Random();
    @Override
    public boolean checkHealth(AbstractAnimal animal) {
        boolean isHealthy = random.nextBoolean();

        animal.setHealthy(isHealthy);

        System.out.printf("Ветеринарный осмотр: %s. Результат: %s%n",
                animal.getName(), isHealthy ? "здоров" : "требует лечения");

        return isHealthy;
    }
}
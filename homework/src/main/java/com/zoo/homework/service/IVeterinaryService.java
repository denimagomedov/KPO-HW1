package com.zoo.homework.service;

import com.zoo.homework.domain.animal.base.AbstractAnimal;

public interface IVeterinaryService {
    boolean checkHealth(AbstractAnimal animal);
}

package com.github.diszexuf.aop.aopproject.service;

import com.github.diszexuf.aop.aopproject.exception.ApplicationException;
import com.github.diszexuf.aop.aopproject.model.Plant;

import java.util.List;

public interface PlantService {

    void addPlant(Plant plant) throws ApplicationException;

    void addPlants(List<Plant> plants) throws ApplicationException;

    List<Plant> getPlantsByType(String type) throws ApplicationException;

    Plant getPlantByName(String name) throws ApplicationException;

    int getPlantCount();
}

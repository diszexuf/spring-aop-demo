package com.github.diszexuf.aop.aopproject.service;

import com.github.diszexuf.aop.aopproject.annotation.Asynchronously;
import com.github.diszexuf.aop.aopproject.annotation.PreInvoke;
import com.github.diszexuf.aop.aopproject.annotation.SuccessLogging;
import com.github.diszexuf.aop.aopproject.annotation.Valid;
import com.github.diszexuf.aop.aopproject.exception.ApplicationException;
import com.github.diszexuf.aop.aopproject.model.Plant;
import com.github.diszexuf.aop.aopproject.model.RoleType;
import com.github.diszexuf.aop.aopproject.utils.ThreadUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@SuccessLogging
public class PlantServiceImpl implements PlantService{

    private final Map<String, Plant> plants = new HashMap<>();

    @Override
    @Asynchronously
    @PreInvoke(roles = RoleType.ADMIN)
    public void addPlant(Plant plant) throws ApplicationException {
        plants.put(plant.getName(), plant);
    }

    @Override
    @Asynchronously
    @PreInvoke(roles = RoleType.ADMIN)
    public void addPlants(@Valid List<Plant> newPlants) throws ApplicationException {
        if (newPlants.size() == 1) {
            throw new ApplicationException("Используйте метод getPlant(Plant plant)");
        }

        plants.putAll(newPlants.stream().collect(Collectors.toMap(Plant::getName, Function.identity())));
    }

    @Override
    @PreInvoke(roles = {RoleType.USER, RoleType.ADMIN})
    public List<Plant> getPlantsByType(String type) throws ApplicationException {
        return plants.values().stream().filter(p -> p.getType().equals(type)).collect(Collectors.toList());
    }

    @Override
    @PreInvoke(roles = {RoleType.USER, RoleType.ADMIN})
    public Plant getPlantByName(String name) throws ApplicationException {
        return plants.get(name);
    }

    @Override
    public int getPlantCount() {
        ThreadUtils.waitTime(1000);
        return plants.size();
    }
}

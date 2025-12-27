package com.github.diszexuf.aop.aopproject.aspect;

import com.github.diszexuf.aop.aopproject.exception.ApplicationException;
import com.github.diszexuf.aop.aopproject.model.Plant;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@Aspect
@Order(3)
public class ValidateAspect {

    private static final Logger LOG = LoggerFactory.getLogger(ValidateAspect.class);

    private static final Map<String, List<String>> PLANTS = new HashMap<>();

    static {
        PLANTS.put("Цветок", List.of("Роза", "Тюльпан", "Маргаритка"));
        PLANTS.put("Дерево", List.of("Сосна", "Дуб", "Береза"));
        PLANTS.put("Трава", List.of("Пшеница", "Кукуруза", "Рожь"));
    }

    @Pointcut("execution(public void add*(@com.github.diszexuf.aop.aopproject.annotation.Valid (*), ..))")
    public void needValidPointCut() {

    }

    @Pointcut("@args(com.github.diszexuf.aop.aopproject.annotation.Model) && execution(public void add*(..))")
    public void needValidPointCutWithAtArgs() {

    }

    @Pointcut("needValidPointCutWithAtArgs() && args(plant)")
    public void validatePlantPointCut(Plant plant) {

    }

    @Before("validatePlantPointCut(plant)")
    public void validateSinglePlant(Plant plant) {
        LOG.info("Валидация растения перед вызовом метода");
        validate(plant);
    }

    @Pointcut("needValidPointCut() && args(plants)")
    public void validatePlantListPointCut(List<Plant> plants) {

    }

    @Before("validatePlantListPointCut(plants)")
    public void validatePlantList(List<Plant> plants) {
        LOG.info("Валидация списка растений перед вызовом метода");
        plants.forEach(this::validate);
    }

    private void validate(Plant plant) {
        if (!PLANTS.containsKey(plant.getType()) |
        PLANTS.get(plant.getType()).stream().noneMatch(p -> p.equals(plant.getName()))) {
            throw new ApplicationException("Ошибка валидации!");
        }
    }
}

package com.github.diszexuf.aop.aopproject;

import com.github.diszexuf.aop.aopproject.model.Plant;
import com.github.diszexuf.aop.aopproject.service.PlantService;
import com.github.diszexuf.aop.aopproject.utils.ThreadUtils;
import com.github.diszexuf.aop.aopproject.utils.UserContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import java.util.List;

@SpringBootApplication
public class AopProjectApplication {

//    @Autowired
//    private IExampleBean bean;

    @Autowired
    private PlantService plantService;

    public static void main(String[] args) {
        SpringApplication.run(AopProjectApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void onReady() {
//        bean.info();

        UserContext.setUsername("admin");

        System.out.println(plantService.getPlantCount());

        plantService.addPlant(new Plant("Роза", "Цветок"));
        ThreadUtils.waitTime(200);

        plantService.getPlantCount();
        System.out.println(plantService.getPlantsByType("Цветок"));
        System.out.println(plantService.getPlantByName("Роза"));

        plantService.addPlants(List.of(new Plant("Кукуруза", "Трава"), new Plant("Дуб", "Дерево")));
        ThreadUtils.waitTime(200);

        System.out.println(plantService.getPlantCount());
        System.out.println(plantService.getPlantsByType("Трава"));
        System.out.println(plantService.getPlantByName("Кукуруза"));

    }

}

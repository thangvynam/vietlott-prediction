package com.namthang.vietlott.prediction.gateway;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.namthang.vietlott.prediction.service.PredictService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Runner implements CommandLineRunner {

    @Autowired
    private PredictService predictService;

    @Override
    public void run(String... args) throws JsonProcessingException {
        System.out.println("Hello World!");
        predictService.predict();
    }
}

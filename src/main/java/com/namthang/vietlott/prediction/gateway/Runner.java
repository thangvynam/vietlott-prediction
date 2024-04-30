package com.namthang.vietlott.prediction.gateway;

import com.namthang.vietlott.prediction.service.CrawlDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class Runner implements CommandLineRunner {

    @Autowired
    private CrawlDataService crawlDataService;

    @Override
    public void run(String... args) throws IOException {
        System.out.println("Hello World!");
        crawlDataService.crawlDataDaily();
        System.out.println("Done");

    }
}

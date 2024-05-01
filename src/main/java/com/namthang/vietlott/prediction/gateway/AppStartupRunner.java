package com.namthang.vietlott.prediction.gateway;

import com.namthang.vietlott.prediction.service.CrawlDataService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Slf4j
public class AppStartupRunner implements CommandLineRunner {

    @Autowired
    private CrawlDataService crawlDataService;

    @Override
    public void run(String... args) throws IOException {
        log.info("Start app with initial data");
        crawlDataService.crawlDataDaily();
        log.info("Finish app with initial data");
    }
}

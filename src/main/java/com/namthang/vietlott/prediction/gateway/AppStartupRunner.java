package com.namthang.vietlott.prediction.gateway;

import com.namthang.vietlott.prediction.bot.FortuneBot;
import com.namthang.vietlott.prediction.service.CrawlDataService;
import com.namthang.vietlott.prediction.service.PredictService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.io.IOException;
import java.util.List;

@Component
@Slf4j
public class AppStartupRunner implements CommandLineRunner {

    @Autowired
    private CrawlDataService crawlDataService;

    @Autowired
    private PredictService predictService;

    @Autowired
    private FortuneBot fortuneBot;

    @Override
    public void run(String... args) throws IOException, TelegramApiException {
        log.info("Start app with initial data");
        crawlDataService.crawlDataDaily();
        List<Integer> result = predictService.predictWithAllData();
        fortuneBot.sendMessage("Data crawled successfully and prediction result is: <b>" + result.toString() + "</b>");
        log.info("Finish app with initial data");
    }
}

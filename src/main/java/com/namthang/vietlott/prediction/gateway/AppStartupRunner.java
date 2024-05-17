package com.namthang.vietlott.prediction.gateway;

import com.namthang.vietlott.prediction.bot.FortuneBot;
import com.namthang.vietlott.prediction.model.VietLottModel;
import com.namthang.vietlott.prediction.service.CrawlDataService;
import com.namthang.vietlott.prediction.service.PredictService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static com.namthang.vietlott.prediction.bot.Constants.LESS_FREQUENT;
import static com.namthang.vietlott.prediction.bot.Constants.MOST_FREQUENT;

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
        List<VietLottModel> data = crawlDataService.crawlDataDaily();
        Map<String, List<Integer>> result = predictService.predict(data);

        fortuneBot.sendMessage("The most frequently occurring digits are: <b>" + result.get(MOST_FREQUENT).toString() + "</b>");
        fortuneBot.sendMessage("The less ones are: <b>" + result.get(LESS_FREQUENT).toString() + "</b>");

        log.info("Finish app with initial data");
    }
}

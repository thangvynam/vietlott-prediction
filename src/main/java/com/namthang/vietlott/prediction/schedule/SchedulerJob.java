package com.namthang.vietlott.prediction.schedule;

import com.namthang.vietlott.prediction.bot.FortuneBot;
import com.namthang.vietlott.prediction.service.CrawlDataService;
import com.namthang.vietlott.prediction.service.PredictService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class SchedulerJob {

    private final CrawlDataService crawlDataService;
    private final PredictService predictService;
    private final FortuneBot fortuneBot;

    @Scheduled(cron = "${cron.expression}")
    public void job() throws IOException {
        log.info("Run job");
        crawlDataService.crawlDataDaily();
        List<Integer> result = predictService.predictWithAllData();
        fortuneBot.sendMessage("Data crawled successfully and prediction result is: " + result.toString());
        log.info("Done job");
    }
}

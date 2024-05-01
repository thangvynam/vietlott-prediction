package com.namthang.vietlott.prediction.schedule;

import com.namthang.vietlott.prediction.service.CrawlDataService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Slf4j
public class SchedulerJob {

    @Autowired
    private CrawlDataService crawlDataService;

    @Scheduled(cron = "${cron.expression}")
    public void job() throws IOException {
        log.info("Run job");
        crawlDataService.crawlDataDaily();
        log.info("Done job");
    }
}

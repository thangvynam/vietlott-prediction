package com.namthang.vietlott.prediction.schedule;

import com.namthang.vietlott.prediction.service.CrawlDataService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Slf4j
@RequiredArgsConstructor
public class SchedulerJob {

    private final CrawlDataService crawlDataService;

    @Scheduled(cron = "${cron.expression}")
    public void job() throws IOException {
        log.info("Run job");
        crawlDataService.crawlDataDaily();
        log.info("Done job");
    }
}

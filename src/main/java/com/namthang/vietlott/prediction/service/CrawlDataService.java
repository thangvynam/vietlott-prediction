package com.namthang.vietlott.prediction.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.namthang.vietlott.prediction.gateway.VietLottDataProvider;
import com.namthang.vietlott.prediction.model.VietLottModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class CrawlDataService {

    private final VietLottDataProvider vietLottDataProvider;
    private final S3Service s3Service;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public void crawlDataDaily() throws IOException {
        final String vietLottData = vietLottDataProvider.getVietLottData();
        if (vietLottData == null || vietLottData.isEmpty()) {
            throw new RuntimeException("No data found");
        }

        final String []result = vietLottData.split("\n");
        final String currentYear = Year.now().toString();
        StringBuilder stringBuilder = new StringBuilder();

        for (String line : result) {
            VietLottModel model = objectMapper.readValue(line, VietLottModel.class);
            LocalDate localDate = LocalDate.parse(model.getDate(), DateTimeFormatter.ISO_LOCAL_DATE);

            if (localDate.getYear() == Integer.parseInt(currentYear)) {
                stringBuilder.append(line).append("\n");
            }
        }

        if (!stringBuilder.isEmpty()) {
            s3Service.uploadFile(currentYear, stringBuilder.toString());
        }
    }

    public void crawlData() throws IOException {
        final String vietLottData = vietLottDataProvider.getVietLottData();
        if (vietLottData == null || vietLottData.isEmpty()) {
            throw new RuntimeException("No data found");
        }

        final String []result = vietLottData.split("\n");
        String year = "2017";
        StringBuilder stringBuilder = new StringBuilder();

        for (String line : result) {
            VietLottModel model = objectMapper.readValue(line, VietLottModel.class);
            LocalDate localDate = LocalDate.parse(model.getDate(), DateTimeFormatter.ISO_LOCAL_DATE);

            if (localDate.getYear() != Integer.parseInt(year)) {
                s3Service.uploadFile(year, stringBuilder.toString());
                year = String.valueOf(localDate.getYear());
                stringBuilder.setLength(0); // reset
            }
            stringBuilder.append(line).append("\n");
        }

        if (!stringBuilder.isEmpty()) {
            s3Service.uploadFile(year, stringBuilder.toString());
        }
    }
}

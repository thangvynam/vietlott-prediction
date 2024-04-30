package com.namthang.vietlott.prediction.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.namthang.vietlott.prediction.config.Config;
import com.namthang.vietlott.prediction.gateway.VietLottDataProvider;
import com.namthang.vietlott.prediction.model.VietLottModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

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

        final String[] result = vietLottData.split("\n");
        final String currentYear = Year.now().toString();
        final StringBuilder stringBuilder = new StringBuilder();
        final List<VietLottModel> data = new ArrayList<>();

        for (String line : result) {
            VietLottModel model = objectMapper.readValue(line, VietLottModel.class);
            LocalDate localDate = LocalDate.parse(model.getDate(), DateTimeFormatter.ISO_LOCAL_DATE);

            if (localDate.getYear() == Integer.parseInt(currentYear)) {
                stringBuilder.append(line).append("\n");
            }

            data.add(model);
        }

        if (!stringBuilder.isEmpty()) {
            s3Service.uploadFile(currentYear, stringBuilder.toString());
        }

        Config.data = data;
    }
}

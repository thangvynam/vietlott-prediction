package com.namthang.vietlott.prediction.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.namthang.vietlott.prediction.gateway.VietLottDataProvider;
import com.namthang.vietlott.prediction.model.VietLottModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PredictService {

    private final VietLottDataProvider vietLottDataProvider;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public void predict() throws JsonProcessingException {
        String vietLottData = getVietLottData();
        if (vietLottData == null || vietLottData.isEmpty()) {
            throw new RuntimeException("No data found");
        }

        final String []result = vietLottData.split("\n");
        final List<VietLottModel> resultModels = new ArrayList<>();
        for (String line : result) {
            VietLottModel model = objectMapper.readValue(line, VietLottModel.class);
            resultModels.add(model);
        }




    }

    private String getVietLottData() {
        return vietLottDataProvider.getVietLottData();
    }
}

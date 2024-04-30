package com.namthang.vietlott.prediction.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.namthang.vietlott.prediction.gateway.VietLottDataProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PredictService {

    private final VietLottDataProvider vietLottDataProvider;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public void predict() throws JsonProcessingException {

    }

    private String getVietLottData() {
        return vietLottDataProvider.getVietLottData();
    }
}

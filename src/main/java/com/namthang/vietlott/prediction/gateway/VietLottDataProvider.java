package com.namthang.vietlott.prediction.gateway;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class VietLottDataProvider {

    private final RestTemplate restTemplate;

    public String getVietLottData() {
        return restTemplate.getForObject("https://raw.githubusercontent.com/vietvudanh/vietlott-data/master/data/power645.jsonl", String.class);
    }
}

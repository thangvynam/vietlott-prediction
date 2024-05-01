package com.namthang.vietlott.prediction.gateway;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class VietLottDataProvider {

    private final RestTemplate restTemplate;

    @Value("${crawl.power645url}")
    private String url;

    public String getVietLottData() {
        return restTemplate.getForObject(url, String.class);
    }
}

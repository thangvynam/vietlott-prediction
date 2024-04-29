package com.namthang.vietlott.prediction.service;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CalculateService {

    public void predictWithAllData(List<Byte> data) {
        System.out.println("Calculate");
    }
}

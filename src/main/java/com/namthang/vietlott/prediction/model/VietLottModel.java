package com.namthang.vietlott.prediction.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VietLottModel {
    private String date;
    private String id;
    private String[] result;
    private byte page;

    @JsonProperty("process_time")
    private String processTime;
}

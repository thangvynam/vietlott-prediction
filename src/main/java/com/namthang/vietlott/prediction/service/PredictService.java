package com.namthang.vietlott.prediction.service;

import com.namthang.vietlott.prediction.config.Config;
import com.namthang.vietlott.prediction.model.VietLottModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class PredictService {

    public List<Integer> predictWithAllData() {
        final List<String> data = new ArrayList<>();
        for (VietLottModel model : Config.data) {
            data.addAll(Arrays.asList(model.getResult()));
        }

        final Map<String, Integer> result = new HashMap<>();
        for (String number : data) {
            result.put(number, result.getOrDefault(number, 0) + 1);
        }

        List<Map.Entry<String, Integer>> sortedEntries = new ArrayList<>(result.entrySet());
        sortedEntries.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        List<Integer> topSixNumbers = new ArrayList<>();
        for (int i = 0; i < Math.min(6, sortedEntries.size()); i++) {
            topSixNumbers.add(Integer.parseInt(sortedEntries.get(i).getKey()));
        }

        Collections.sort(topSixNumbers);
        return topSixNumbers;
    }
}

package com.namthang.vietlott.prediction.service;

import com.namthang.vietlott.prediction.model.VietLottModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

import static com.namthang.vietlott.prediction.bot.Constants.LESS_FREQUENT;
import static com.namthang.vietlott.prediction.bot.Constants.MOST_FREQUENT;

@Service
@RequiredArgsConstructor
public class PredictService {

    public Map<String, List<Integer>> predict(final List<VietLottModel> input) {
        final List<String> data = new ArrayList<>();
        for (VietLottModel model : input) {
            data.addAll(Arrays.asList(model.getResult()));
        }

        final Map<String, Integer> calculateFrequency = calculateFrequency(data);
        Map<String, List<Integer>> result = new HashMap<>();

        result.put(MOST_FREQUENT, predictWithMostFrequentNumber(calculateFrequency));
        result.put(LESS_FREQUENT, predictWithLessFrequentNumber(calculateFrequency));

        return result;
    }

    private List<Integer> predictWithMostFrequentNumber(final Map<String, Integer> input) {
        List<Map.Entry<String, Integer>> sortedEntries = new ArrayList<>(input.entrySet());
        sortedEntries.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        List<Integer> topSixNumbers = new ArrayList<>();
        for (int i = 0; i < Math.min(6, sortedEntries.size()); i++) {
            topSixNumbers.add(Integer.parseInt(sortedEntries.get(i).getKey()));
        }

        Collections.sort(topSixNumbers);
        return topSixNumbers;
    }

    private List<Integer> predictWithLessFrequentNumber(final Map<String, Integer> input) {
        List<Map.Entry<String, Integer>> sortedEntries = new ArrayList<>(input.entrySet());
        sortedEntries.sort(Map.Entry.comparingByValue(Comparator.naturalOrder()));

        List<Integer> topSixNumbers = new ArrayList<>();
        for (int i = 0; i < Math.min(6, sortedEntries.size()); i++) {
            topSixNumbers.add(Integer.parseInt(sortedEntries.get(i).getKey()));
        }

        Collections.sort(topSixNumbers);
        return topSixNumbers;
    }

    private Map<String, Integer> calculateFrequency(final List<String> data) {
        final Map<String, Integer> result = new HashMap<>();
        for (String number : data) {
            result.put(number, result.getOrDefault(number, 0) + 1);
        }
        return result;
    }
}

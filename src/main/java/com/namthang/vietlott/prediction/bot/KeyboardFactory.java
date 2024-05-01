package com.namthang.vietlott.prediction.bot;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.List;

public class KeyboardFactory {

    public static ReplyKeyboard optionsPredict(){
        KeyboardRow row = new KeyboardRow();
        row.add("With all data");
        row.add("Predict commonly occurring numbers by weekday");
        return new ReplyKeyboardMarkup(List.of(row));
    }
}

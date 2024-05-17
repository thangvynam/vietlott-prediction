package com.namthang.vietlott.prediction.bot;

import com.namthang.vietlott.prediction.model.VietLottModel;
import com.namthang.vietlott.prediction.service.CrawlDataService;
import com.namthang.vietlott.prediction.service.PredictService;
import org.telegram.abilitybots.api.db.DBContext;
import org.telegram.abilitybots.api.sender.SilentSender;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardRemove;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static com.namthang.vietlott.prediction.bot.Constants.HELP_TEXT;
import static com.namthang.vietlott.prediction.bot.Constants.START_TEXT;

public class ResponseHandler {
    private final SilentSender sender;
    private final Map<Long, UserState> chatStates;

    private final PredictService predictService;
    private final CrawlDataService crawlDataService;

    public ResponseHandler(SilentSender sender, DBContext db, PredictService predictService, CrawlDataService crawlDataService) {
        this.sender = sender;
        this.chatStates = db.getMap(Constants.CHAT_STATES);
        this.predictService = predictService;
        this.crawlDataService = crawlDataService;
    }

    public void replyToStart(long chatId) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId);
        message.setText(START_TEXT);
        sender.execute(message);
        chatStates.put(chatId, UserState.AWAITING_NAME);
    }

    public void replyToButtons(long chatId, Message message) throws IOException {
        if (message.getText().equalsIgnoreCase("/stop")) {
            stopChat(chatId);
        }

        if (message.getText().equalsIgnoreCase("/help")) {
            help(chatId);
            return;
        }

        if (message.getText().equalsIgnoreCase("/start")) {
            replyToStart(chatId);
            return;
        }

        switch (chatStates.get(chatId)) {
            case AWAITING_NAME -> replyToName(chatId, message);
            case PREDICTION_SELECTION -> replyToPredictionSelection(chatId, message);
            default -> unexpectedMessage(chatId);
        }
    }

    private void unexpectedMessage(long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("I did not expect that.");
        sender.execute(sendMessage);
    }

    private void stopChat(long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Thank you for your trust. See you soon!\nPress /start to order again");
        chatStates.remove(chatId);
        sendMessage.setReplyMarkup(new ReplyKeyboardRemove(true));
        sender.execute(sendMessage);
    }

    private void help(long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText(HELP_TEXT);
        sendMessage.setReplyMarkup(new ReplyKeyboardRemove(true));
        sender.execute(sendMessage);
    }

    private void promptWithKeyboardForState(long chatId, String text, ReplyKeyboard YesOrNo, UserState awaitingReorder) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText(text);
        sendMessage.setReplyMarkup(YesOrNo);
        sender.execute(sendMessage);
        chatStates.put(chatId, awaitingReorder);
    }

    private void replyToPredictionSelection(long chatId, Message message) throws IOException {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);

        if ("with all data".equalsIgnoreCase(message.getText())) {
            sendMessage.setText("Got it! Please await me a moment");
            List<VietLottModel> data = crawlDataService.crawlDataDaily();
            Map<String, List<Integer>> result = predictService.predict(data);

            sendMessage.setText(result.toString());
            sendMessage.setReplyMarkup(KeyboardFactory.optionsPredict());
            sender.execute(sendMessage);
            chatStates.put(chatId, UserState.PREDICTION_SELECTION);
        } else if ("Predict commonly occurring numbers by weekday".equalsIgnoreCase(message.getText())) {
            promptWithKeyboardForState(chatId, "Be about to support this feature soon! Please select from another option below",
                    KeyboardFactory.optionsPredict(),
                    UserState.PREDICTION_SELECTION);
        } else {
            promptWithKeyboardForState(chatId, "We don't support it yet " + message.getText() + ". Please select from the options below",
                    KeyboardFactory.optionsPredict(),
                    UserState.PREDICTION_SELECTION);
        }

    }

    private void replyToName(long chatId, Message message) {
        promptWithKeyboardForState(chatId, "Hope you are doing well today,  " + message.getText() + ". What would you like to have?",
                KeyboardFactory.optionsPredict(),
                UserState.PREDICTION_SELECTION);
    }

    public boolean userIsActive(Long chatId) {
        return chatStates.containsKey(chatId);
    }
}

package com.namthang.vietlott.prediction.bot;

import com.namthang.vietlott.prediction.service.CrawlDataService;
import com.namthang.vietlott.prediction.service.PredictService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.abilitybots.api.bot.AbilityBot;
import org.telegram.abilitybots.api.bot.BaseAbilityBot;
import org.telegram.abilitybots.api.objects.Ability;
import org.telegram.abilitybots.api.objects.Flag;
import org.telegram.abilitybots.api.objects.Reply;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.io.IOException;
import java.util.function.BiConsumer;

import static org.telegram.abilitybots.api.objects.Locality.USER;
import static org.telegram.abilitybots.api.objects.Privacy.PUBLIC;
import static org.telegram.abilitybots.api.util.AbilityUtils.getChatId;

@Component
public class FortuneBot extends AbilityBot {
    private final ResponseHandler responseHandler;

    @Value("${bot.chatId}")
    private long chatId;

    @Autowired
    public FortuneBot(final PredictService predictService, final CrawlDataService crawlDataService,
                      @Value("${bot.token}") final String token, @Value("${bot.username}") final String username) {
        super(token, username);
        responseHandler = new ResponseHandler(silent, db, predictService, crawlDataService);
    }
    @Override
    public long creatorId() {
        return 1L;
    }

    public Ability startBot() {
        return Ability
                .builder()
                .name("start")
                .info(Constants.START_TEXT)
                .locality(USER)
                .privacy(PUBLIC)
                .action(ctx -> responseHandler.replyToStart(ctx.chatId()))
                .build();
    }

    public Reply replyToButtons() {
        BiConsumer<BaseAbilityBot, Update> action = (abilityBot, upd) -> {
            try {
                responseHandler.replyToButtons(getChatId(upd), upd.getMessage());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        };
        return Reply.of(action, Flag.TEXT, upd -> responseHandler.userIsActive(getChatId(upd)));
    }

    public void sendMessage(String message) throws TelegramApiException {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText(message);
        sendMessage.enableHtml(true);
        sender.execute(sendMessage);
    }
}

package com.finpilot.bot;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.telegram.telegrambots.longpolling.util.DefaultLongPollingUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

/**
 * 텔레그램 업데이트를 받아 응답하는 봇. 지금은 ping → pong 만 처리한다.
 */
@Slf4j
@RequiredArgsConstructor
public class FinPilotBot extends DefaultLongPollingUpdateConsumer {

    private final TelegramClient telegramClient;

    @Override
    public void consume(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return;
        }
        Message message = update.getMessage();
        log.info("수신 chatId={} text={}", message.getChatId(), message.getText());

        String reply = replyTo(message.getText());
        if (reply == null) {
            return;
        }
        try {
            telegramClient.execute(SendMessage.builder()
                    .chatId(message.getChatId())
                    .text(reply)
                    .build());
        } catch (TelegramApiException e) {
            log.error("메시지 전송 실패 chatId={}", message.getChatId(), e);
        }
    }

    static String replyTo(String text) {
        String command = text.trim();
        if (command.equalsIgnoreCase("ping") || command.equalsIgnoreCase("/ping")) {
            return "pong";
        }
        if (command.equals("/start")) {
            return "FinPilot 봇입니다. ping 을 보내보세요.";
        }
        return null;
    }
}

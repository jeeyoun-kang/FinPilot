package com.finpilot.bot;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.meta.api.methods.GetMe;
import org.telegram.telegrambots.meta.api.objects.User;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@Slf4j
@Configuration
@EnableConfigurationProperties(TelegramBotProperties.class)
public class TelegramBotConfig {

    @Bean
    TelegramClient telegramClient(TelegramBotProperties properties) {
        return new OkHttpTelegramClient(properties.hasToken() ? properties.token() : "");
    }

    @Bean
    FinPilotBot finPilotBot(TelegramClient telegramClient) {
        return new FinPilotBot(telegramClient);
    }

    /**
     * 롱폴링 시작. 토큰이 없으면 봇 없이 앱만 띄운다 (테스트/DB 작업용).
     * 토큰이 잘못됐으면 getMe 단계에서 실패해 앱 기동이 중단된다.
     */
    @Bean(destroyMethod = "close")
    TelegramBotsLongPollingApplication telegramBotsApplication(TelegramBotProperties properties,
                                                              TelegramClient telegramClient,
                                                              FinPilotBot bot) throws TelegramApiException {
        TelegramBotsLongPollingApplication application = new TelegramBotsLongPollingApplication();
        if (!properties.hasToken()) {
            log.warn("TELEGRAM_BOT_TOKEN 이 설정되지 않아 텔레그램 봇을 시작하지 않습니다.");
            return application;
        }
        User me = telegramClient.execute(new GetMe());
        application.registerBot(properties.token(), bot);
        log.info("텔레그램 봇 연결 완료: @{}", me.getUserName());
        return application;
    }
}

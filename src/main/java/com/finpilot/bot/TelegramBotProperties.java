package com.finpilot.bot;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * telegram.bot.* 설정. 토큰은 환경변수 TELEGRAM_BOT_TOKEN 으로 주입한다.
 */
@ConfigurationProperties(prefix = "telegram.bot")
public record TelegramBotProperties(String token) {

    public boolean hasToken() {
        return token != null && !token.isBlank();
    }
}

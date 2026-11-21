package com.finpilot.bot;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class FinPilotBotTest {

    @Test
    void pingReturnsPong() {
        assertEquals("pong", FinPilotBot.replyTo("ping"));
        assertEquals("pong", FinPilotBot.replyTo(" PING "));
        assertEquals("pong", FinPilotBot.replyTo("/ping"));
    }

    @Test
    void unknownTextIsIgnored() {
        assertNull(FinPilotBot.replyTo("hello"));
    }
}

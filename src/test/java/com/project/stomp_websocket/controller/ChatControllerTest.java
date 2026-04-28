package com.project.stomp_websocket.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class ChatControllerTest {

    private ChatController chatController;

    @BeforeEach
    void setUp() {
        chatController = new ChatController();
    }

    @Test
    @DisplayName("sendMessage returns the same message received")
    void sendMessage_returnsEchoMessage() {
        String message = "Hello, World!";

        String result = chatController.sendMessage(message);

        assertThat(result).isEqualTo(message);
    }

    @Test
    @DisplayName("sendMessage handles empty string without errors")
    void sendMessage_handlesEmptyString() {
        String result = chatController.sendMessage("");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @DisplayName("sendMessage handles various message formats")
    @ValueSource(strings = {
        "Hello",
        "¡Hola Mundo!",
        "Test 123",
        "Special chars: @#$%^&*()",
        "  spaces  ",
        "newline\ncharacter"
    })
    void sendMessage_handlesVariousFormats(String message) {
        String result = chatController.sendMessage(message);

        assertThat(result).isEqualTo(message);
    }

    @Test
    @DisplayName("sendMessage handles a long message")
    void sendMessage_handlesLongMessage() {
        String longMessage = "A".repeat(10_000);

        String result = chatController.sendMessage(longMessage);

        assertThat(result).isEqualTo(longMessage);
        assertThat(result).hasSize(10_000);
    }
}

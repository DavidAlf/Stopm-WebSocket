package com.project.stomp_websocket;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class WebSocketIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    @DisplayName("SockJS info endpoint responds with 200 OK")
    void sockJsInfoEndpoint_returnsOk() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/stompWebsocket/info",
                String.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    @DisplayName("SockJS info endpoint returns websocket capability in response body")
    void sockJsInfoEndpoint_reportsWebSocketSupport() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/stompWebsocket/info",
                String.class);

        assertThat(response.getBody()).contains("websocket");
    }

    @Test
    @DisplayName("SockJS info endpoint returns a valid entropy value")
    void sockJsInfoEndpoint_returnsEntropy() {
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/stompWebsocket/info",
                String.class);

        assertThat(response.getBody()).contains("entropy");
    }
}

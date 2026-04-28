package com.project.stomp_websocket.config;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.StompWebSocketEndpointRegistration;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class WebSocketConfigTest {

    private WebSocketConfig webSocketConfig;

    @BeforeEach
    void setUp() {
        webSocketConfig = new WebSocketConfig();
    }

    @Test
    @DisplayName("configureMessageBroker enables /topic simple broker")
    void configureMessageBroker_enablesTopicBroker() {
        MessageBrokerRegistry registry = mock(MessageBrokerRegistry.class);

        webSocketConfig.configureMessageBroker(registry);

        verify(registry).enableSimpleBroker("/topic");
    }

    @Test
    @DisplayName("configureMessageBroker sets /app as application destination prefix")
    void configureMessageBroker_setsAppDestinationPrefix() {
        MessageBrokerRegistry registry = mock(MessageBrokerRegistry.class);

        webSocketConfig.configureMessageBroker(registry);

        verify(registry).setApplicationDestinationPrefixes("/app");
    }

    @Test
    @DisplayName("registerStompEndpoints registers /stompWebsocket endpoint")
    void registerStompEndpoints_registersCorrectEndpoint() {
        StompEndpointRegistry registry = mock(StompEndpointRegistry.class);
        StompWebSocketEndpointRegistration registration = mock(StompWebSocketEndpointRegistration.class);

        when(registry.addEndpoint("/stompWebsocket")).thenReturn(registration);
        when(registration.setAllowedOriginPatterns(any())).thenReturn(registration);

        webSocketConfig.registerStompEndpoints(registry);

        verify(registry).addEndpoint("/stompWebsocket");
    }

    @Test
    @DisplayName("registerStompEndpoints sets allowed origin for the HTML client")
    void registerStompEndpoints_setsAllowedOriginPattern() {
        StompEndpointRegistry registry = mock(StompEndpointRegistry.class);
        StompWebSocketEndpointRegistration registration = mock(StompWebSocketEndpointRegistration.class);

        when(registry.addEndpoint("/stompWebsocket")).thenReturn(registration);
        when(registration.setAllowedOriginPatterns(any())).thenReturn(registration);

        webSocketConfig.registerStompEndpoints(registry);

        verify(registration).setAllowedOriginPatterns("http://127.0.0.1:5500");
    }

    @Test
    @DisplayName("registerStompEndpoints enables SockJS fallback transport")
    void registerStompEndpoints_enablesSockJsFallback() {
        StompEndpointRegistry registry = mock(StompEndpointRegistry.class);
        StompWebSocketEndpointRegistration registration = mock(StompWebSocketEndpointRegistration.class);

        when(registry.addEndpoint("/stompWebsocket")).thenReturn(registration);
        when(registration.setAllowedOriginPatterns(any())).thenReturn(registration);

        webSocketConfig.registerStompEndpoints(registry);

        verify(registration).withSockJS();
    }
}

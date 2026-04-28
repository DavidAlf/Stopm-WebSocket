package com.project.stomp_websocket;

import com.project.stomp_websocket.config.WebSocketConfig;
import com.project.stomp_websocket.controller.ChatController;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class StompWebsocketApplicationTests {

	@Autowired
	private ApplicationContext context;

	@Test
	@DisplayName("Spring application context loads successfully")
	void contextLoads() {
		assertThat(context).isNotNull();
	}

	@Test
	@DisplayName("ChatController bean is registered in the context")
	void chatControllerBeanIsPresent() {
		assertThat(context.containsBean("chatController")).isTrue();
		assertThat(context.getBean("chatController")).isInstanceOf(ChatController.class);
	}

	@Test
	@DisplayName("WebSocketConfig bean is registered in the context")
	void webSocketConfigBeanIsPresent() {
		assertThat(context.getBean(WebSocketConfig.class)).isNotNull();
	}
}

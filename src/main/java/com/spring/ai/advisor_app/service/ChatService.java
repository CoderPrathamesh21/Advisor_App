package com.spring.ai.advisor_app.service;

import reactor.core.publisher.Flux;

public interface ChatService {

    String chatTemplate(String query);

    Flux<String> streamChatTemplate(String query);
}

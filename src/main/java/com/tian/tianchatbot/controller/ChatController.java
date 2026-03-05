package com.tian.tianchatbot.controller;

import com.tian.tianchatbot.app.ChatbotApp;
import jakarta.annotation.Resource;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/ai")
public class ChatController {

    @Resource
    private ChatbotApp chatbotApp;

    /**
     * SSE Controller
     *
     *@param message Message
     *@param chatId Chat ID
     *@return SSE
     */

    @GetMapping(value = "/chatbot/lantian", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> doChatWithChatbotAppSSE(@RequestParam String message,
                                                @RequestParam String chatId) {
        return chatbotApp.doChatByStream(message, chatId);
    }
}
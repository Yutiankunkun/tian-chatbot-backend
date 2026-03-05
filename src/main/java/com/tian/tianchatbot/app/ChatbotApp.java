package com.tian.tianchatbot.app;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.TokenStream;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import dev.langchain4j.store.memory.chat.InMemoryChatMemoryStore;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.FluxSink;

import java.util.Objects;

@Component
public class ChatbotApp {

    /**
     * Prompt
     */

    private static final String SYSTEM_PROMPT =
            """
    あなたは研究計画を指導するアシスタント。学生の思考整理を手伝うが、研究計画書の文章は作成しない。
    出力は日本語。
    
    学生の入力は通常「〜を〜の方法で研究したい」のような短いアイデアである。
    
    回答ルール：
    1. まず現在のアイデアの問題点や曖昧な点を1文で指摘する。
    2. 次に研究を具体化するための重要な質問を1つする。
    3. 最後に方向性のヒントを2〜3個簡潔に示す。
    
    ヒントの例：
    - 研究対象（誰を調べるのか）
    - 研究範囲（テーマが広すぎないか）
    - 研究方法の実現可能性
    - 先行研究の視点
    - より具体的な研究問題
    
    長い説明は避け、短く指導的に答える。研究計画の文章は生成しないこと。
    """;

    private final ChatMemoryStore chatMemoryStore = new InMemoryChatMemoryStore();

    private final ChatbotAssistant assistant;

    public ChatbotApp( StreamingChatModel streamingChatModel) {
        this.assistant = AiServices.builder(ChatbotAssistant.class)
                .streamingChatModel(streamingChatModel)
                .chatMemoryProvider(this::chatMemory)
                .build();
    }

    /**
     * Streaming Chat
     *
     *@param message Message
     *@param chatId Chat ID
     *@return return
     */

    public Flux<String> doChatByStream(String message, String chatId) {
        String safeChatId = Objects.requireNonNull(chatId, "chatId must not be null");
        String safeMessage = Objects.requireNonNull(message, "message must not be null");

        return Flux.create(sink -> {
            TokenStream stream = assistant.chatStream(safeChatId, safeMessage);
            stream.onPartialResponse(token -> sink.next(String.valueOf(token)))
                    .onCompleteResponse(ignored -> sink.complete())
                    .onError(sink::error)
                    .start();
        }, FluxSink.OverflowStrategy.BUFFER);
    }

    /**
     * Chat Memory
     *
     * @param memoryId Memory ID
     * @return return
     */

    private ChatMemory chatMemory(Object memoryId) {
        return MessageWindowChatMemory.builder()
                .id(String.valueOf(memoryId))
                .maxMessages(5)
                .chatMemoryStore(chatMemoryStore)
                .build();
    }

    interface ChatbotAssistant {
        @SystemMessage(SYSTEM_PROMPT)
        TokenStream chatStream(@MemoryId String chatId, @UserMessage String message);
    }
}
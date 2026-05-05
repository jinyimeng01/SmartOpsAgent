package com.example.controller;

import com.example.model.ChatResponse;
import com.example.model.Result;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("/chat")
    public Result<ChatResponse> chat(@RequestParam String question) {
        String answer = chatClient.prompt(question).call().content();
        return Result.ok(new ChatResponse(answer));
    }
}

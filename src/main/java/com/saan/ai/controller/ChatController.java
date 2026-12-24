package com.saan.ai.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @PostMapping("/chat")
    public OutputMessage chat(@RequestBody @Valid InputMessage input) {
        String response = chatClient
                .prompt(input.prompt())
                .call()
                .content();
        return new OutputMessage(response);
    }

    record InputMessage(@NotBlank String prompt) {}
    record OutputMessage(String message) {}
}

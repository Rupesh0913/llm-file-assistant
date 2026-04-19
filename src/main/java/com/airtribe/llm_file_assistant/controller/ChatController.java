package com.airtribe.llm_file_assistant.controller;

import com.airtribe.llm_file_assistant.service.FileToolsService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final ChatClient chatClient;
    private final FileToolsService fileToolsService;

    public ChatController(ChatClient.Builder builder,
                          FileToolsService fileToolsService) {
        this.chatClient = builder.build();
        this.fileToolsService = fileToolsService;
    }

    @PostMapping
    public String chat(@RequestBody String message) {

        return chatClient.prompt()
                .user(message)
                .tools(fileToolsService)
                .call()
                .content();
    }
}

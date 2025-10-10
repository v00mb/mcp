package com.example.mcp_client.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mcp")
public class McpClientController {

    private final ChatClient chatClient;

    public McpClientController(SyncMcpToolCallbackProvider toolCallbackProvider, ChatClient.Builder chatClientBuilder, ToolCallbackProvider tools) {
        ToolCallback[] toolCallbacks = toolCallbackProvider.getToolCallbacks();
        this.chatClient = chatClientBuilder.defaultToolCallbacks(toolCallbacks)
                .build();
    }

    @GetMapping
    public String chat(@RequestParam String query) {
        return chatClient.prompt(query)
                .call()
                .content();
    }

}
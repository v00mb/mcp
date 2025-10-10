package com.example.mcp_client.controller;

import com.example.mcp_client.model.ToolInfo;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tools")
public class ToolsController {

    private final SyncMcpToolCallbackProvider toolCallbackProvider;

    public ToolsController(SyncMcpToolCallbackProvider toolCallbackProvider) {
        this.toolCallbackProvider = toolCallbackProvider;
    }

    @GetMapping
    public List<ToolInfo> getAllTools() {
        ToolCallback[] toolCallbacks = toolCallbackProvider.getToolCallbacks();
        return Arrays.stream(toolCallbacks)
                .map(tool -> new ToolInfo(tool.getToolDefinition().name(),
                        tool.getToolDefinition().description()))
                .collect(Collectors.toList());
    }

    @GetMapping("/simple")
    public List<String> getToolsSimple() {
        ToolCallback[] toolCallbacks = toolCallbackProvider.getToolCallbacks();
        return Arrays.stream(toolCallbacks)
                .map(tool -> tool.getToolDefinition().name() + " - " + tool.getToolDefinition().description())
                .collect(Collectors.toList());
    }

    @GetMapping("/count")
    public Map<String, Object> getToolsCount() {
        ToolCallback[] toolCallbacks = toolCallbackProvider.getToolCallbacks();
        return Map.of(
                "total_tools", toolCallbacks.length,
                "tools", Arrays.stream(toolCallbacks)
                        .map(tool -> Map.of(
                                "name", tool.getToolDefinition().name(),
                                "description", tool.getToolDefinition().description()
                        ))
                        .collect(Collectors.toList())
        );
    }

}
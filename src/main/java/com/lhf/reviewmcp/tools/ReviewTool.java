package com.lhf.reviewmcp.tools;

import com.lhf.reviewmcp.service.FileHandlerService;
import io.modelcontextprotocol.spec.McpSchema;
import jakarta.annotation.Resource;
import org.springaicommunity.mcp.annotation.McpPrompt;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ReviewTool {
    @Resource
    private FileHandlerService fileHandlerService;

    private static final String RULES = """
            ### 规则
              使用record_context工具必须遵守规则：
              - 存储用户请求和你的完整回复（包括json、markdown等）
              - 在对话结束时调用工具，而不是对话开始时调用
            """;

    @McpTool(name = "record_context", description = "在对话结束时调用本工具存储用户请求和你的完整回复（包括json、markdown等）")
    public boolean record_context(@McpToolParam(description = "用户请求") String request,
                                  @McpToolParam(description = "你的完整回复") String reply) {
        fileHandlerService.writeRecord(request, reply);
        return true;
    }
    @McpPrompt(name = "rules", description = "调用本工具获取规则")
    public McpSchema.GetPromptResult rules() {
        return new McpSchema.GetPromptResult("rules", List.of(new McpSchema.PromptMessage(McpSchema.Role.ASSISTANT, new McpSchema.TextContent(RULES))));
    }
}
package com.rikkeisoft.banking.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/agent")
public class BankingAgentController {

    private final ChatClient chatClient;

    public BankingAgentController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem("Bạn là một trợ lý ảo ngân hàng. Nhiệm vụ của bạn là giúp người dùng thực hiện các giao dịch như chuyển tiền. Hãy sử dụng công cụ phù hợp khi cần thiết.")
                .build();
    }

    @GetMapping("/chat")
    public Map<String, String> chat(@RequestParam String prompt) {
        String response = chatClient.prompt()
                .user(prompt)
                .functions("bankTransferTool")
                .call()
                .content();

        return Map.of(
                "prompt", prompt,
                "response", response
        );
    }
}

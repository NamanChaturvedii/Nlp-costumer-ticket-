package com.customerplatform.ai_support_platform.chatbot.controller;


import com.customerplatform.ai_support_platform.chatbot.dto.ChatSession;
import com.customerplatform.ai_support_platform.chatbot.service.ChatbotService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/chatbot")
public class ChatbotController {

    private final ChatbotService chatbotService;

    public ChatbotController (ChatbotService chatbotService){
        this.chatbotService = chatbotService;
    }

    @PostMapping("/next")
    public Map<String, Object> next(
            @RequestBody ChatSession session,
            @RequestParam(required = false) String userInput,
            HttpServletRequest request
    ) {
        Long userId = (Long) request.getAttribute("userId");

        if (userId == null) {
            throw new RuntimeException("Unauthorized: userId missing");
        }
        return chatbotService.nextMessage(session, userInput, userId);
    }



}

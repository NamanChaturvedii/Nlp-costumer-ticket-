package com.customerplatform.ai_support_platform.chatbot.service;

import com.customerplatform.ai_support_platform.chatbot.dto.ChatSession;
import com.customerplatform.ai_support_platform.ticket.service.TicketService;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ChatbotService {

    private final TicketService ticketService;

    public ChatbotService(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    public Map<String, Object> nextMessage(ChatSession session, String userInput, Long userId) {

        // STEP 0
        if (session.getStep() == 0) {
            if (userInput == null || !userInput.equalsIgnoreCase("start")) {
                return Map.of(
                        "message", "Hi 👋 To begin, please type 'start'",
                        "step", 0
                );
            }

            session.setStep(1);
            return Map.of(
                    "message", "Please describe your issue.",
                    "step", 1
            );
        }

        // STEP 1
        if (session.getStep() == 1) {
            if (userInput == null || userInput.trim().isEmpty()) {
                return Map.of(
                        "message", "Please describe your issue to continue.",
                        "step", 1
                );
            }

            session.setIssue(userInput.trim());
            session.setStep(2);

            return Map.of(
                    "message", "Is this issue urgent? (yes/no)",
                    "step", 2
            );
        }

        // STEP 2
        if (session.getStep() == 2) {

            if (userInput == null || userInput.trim().isEmpty()) {
                return Map.of(
                        "message", "Please reply with yes or no.",
                        "step", 2
                );
            }

            String input = userInput.toLowerCase().trim();

            if (input.equals("yes") || input.equals("y")) {
                session.setUrgent(true);
            } else if (input.equals("no") || input.equals("n")) {
                session.setUrgent(false);
            } else {
                return Map.of(
                        "message", "Please reply with yes or no.",
                        "step", 2
                );
            }

            session.setStep(3);

            String finalMessage = session.getIssue();
            if (finalMessage == null) {
                finalMessage = "General issue";
            }

            if (session.getUrgent()) {
                finalMessage += " urgent";
            }


            ticketService.createTicket(finalMessage, userId);

            return Map.of(
                    "message", "✅ Your ticket has been created successfully.",
                    "step", 3
            );
        }

        return Map.of(
                "message", "Session ended. Please type 'start' to begin again.",
                "step", -1
        );
    }
}

package com.customerplatform.ai_support_platform.nlp.service;


import com.customerplatform.ai_support_platform.nlp.dto.NlpDecisionResult;
import org.springframework.stereotype.Service;

@Service
public class NlpDecisionService {

    public  String normalizeText(String text){
        return text.toLowerCase().trim();
    }

    public String detectIntent(String message) {
        String text = normalizeText(message);

        if (text.contains("payment") || text.contains("refund") || text.contains("money")) {
            return "PAYMENT_ISSUE";
        }

        if (text.contains("login") || text.contains("password") || text.contains("otp")) {
            return "LOGIN_ISSUE";
        }

        if (text.contains("delivery") || text.contains("order") || text.contains("shipping")) {
            return "DELIVERY_ISSUE";
        }

        return "GENERAL_QUERY";
    }

    public String detectPriority(String message) {
        String text = normalizeText(message);

        if (text.contains("urgent") || text.contains("asap") || text.contains("immediately")) {
            return "HIGH";
        }

        if (text.contains("not working") || text.contains("failed") || text.contains("error")) {
            return "MEDIUM";
        }

        return "LOW";
    }

    public NlpDecisionResult analyze(String message){
        String intent = detectIntent(message);
        String priority = detectPriority(message);
        return  new NlpDecisionResult(intent,priority);
    }

}

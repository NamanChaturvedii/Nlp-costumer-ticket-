package com.customerplatform.ai_support_platform.nlp.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class NlpDecisionResult {
    private String intent;
    private String priority;
}

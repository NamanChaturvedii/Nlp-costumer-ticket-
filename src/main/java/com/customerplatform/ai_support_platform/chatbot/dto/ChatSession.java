package com.customerplatform.ai_support_platform.chatbot.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChatSession {

    private int step;   // step 0 to 3
    private  String issue;
    private Boolean urgent;

}

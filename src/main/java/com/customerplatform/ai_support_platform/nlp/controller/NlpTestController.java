package com.customerplatform.ai_support_platform.nlp.controller;


import com.customerplatform.ai_support_platform.nlp.dto.NlpDecisionResult;
import com.customerplatform.ai_support_platform.nlp.service.NlpDecisionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/nlp")
public class NlpTestController {

    private final NlpDecisionService nlpDecisionService;


    public NlpTestController(NlpDecisionService nlpDecisionService){
        this.nlpDecisionService = nlpDecisionService;
    }

    @PostMapping("/analyze")
    public NlpDecisionResult analyze(@RequestBody String message){
        return nlpDecisionService.analyze(message);
    }

}

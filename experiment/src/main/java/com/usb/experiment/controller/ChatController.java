package com.usb.experiment.controller;

import com.usb.experiment.service.AiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {
    private final AiService aiService;

    public ChatController(AiService aiService){
        this.aiService=aiService;
    }

    @GetMapping("/ask")
    public String chat(@RequestParam(value="message") String message){
        return aiService.getAiResponse(message);
    }

}

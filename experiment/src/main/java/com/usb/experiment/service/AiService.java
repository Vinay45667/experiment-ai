package com.usb.experiment.service;

import com.usb.experiment.entity.Poem;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiService {
    private final ChatClient chatClient;

    AiService(ChatClient.Builder chatClientBuilder){
        this.chatClient=chatClientBuilder.build();
    }
   public String getAiResponse(String message){
       return chatClient.prompt().user(message).call().content();
   }

}

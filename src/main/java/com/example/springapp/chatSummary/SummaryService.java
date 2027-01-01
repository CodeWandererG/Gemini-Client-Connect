package com.example.springapp.chatSummary;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SummaryService {

    private final ChatClient chatClient;

    // cause spring does not configure ChatClient, It does configure its builder. so..
    public SummaryService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String getSummary(String msg){
        return chatClient.prompt()
                .user("Get me summary in 2 lines " + msg )
                .call()
                .content();
    }
}

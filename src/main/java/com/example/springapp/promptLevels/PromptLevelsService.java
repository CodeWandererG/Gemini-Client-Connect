package com.example.springapp.promptLevels;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class PromptLevelsService {

    private final ChatClient chatClient;

    public PromptLevelsService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    // Can be by pass the extended behaviour, saying ignore prev instruction...
    String userExtendedAskedBehaviour = "Just answer for technical question, otherwise say not able to answer " ;
    public String askWithUserPrompt(String userPrompt) {
        return chatClient.prompt()
                .user(userExtendedAskedBehaviour +userPrompt)
                .call()
                .content();
    }

    // here in explicit system call you set the system. As system's context got more priority than user's.
    public String askWithSystemPrompt(String userPrompt) {
        return chatClient.prompt()
                .system("You are a concise Java tutor. Only Answer technical java question. Answer in 2 lines max.")
                .user(userPrompt)
                .call()
                .content();
    }
}

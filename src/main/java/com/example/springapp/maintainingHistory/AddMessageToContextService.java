package com.example.springapp.maintainingHistory;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddMessageToContextService {

    private final ChatClient chatClient;

    public AddMessageToContextService(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }

    private List<Message> history = new ArrayList<>();

    public String addMessage(String message){
        // send this message to gemini llm + have to maintain the history

        /*
         this will ask a specific question to llm , It will not have context to prev chat , i have
         to maintain that explicitly, llm doesn't maintain any history, I have to maintain and pass
         it to llm everytime i want to get details from prev chat.

        return chatClient.prompt()
                .user("I want to know "+ message)
                .call()
                .content();

         */

        // user message
        history.add(new UserMessage(message));

        String replyFromLLM =  chatClient.prompt()
                .messages(history)
                .call()
                .content();

        // llm replied
        history.add(new AssistantMessage(replyFromLLM == null ? "Couldn't get any reply from llm " : replyFromLLM));

        return  replyFromLLM;
    }

}

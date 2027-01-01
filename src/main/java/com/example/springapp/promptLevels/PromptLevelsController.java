package com.example.springapp.promptLevels;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PromptLevelsController {

    @Autowired
    private PromptLevelsService promptLevelsService;

    @PostMapping("/userPrompt")
    public String userPrompt(@RequestBody String userPrompt) {
        return promptLevelsService.askWithUserPrompt(userPrompt);
    }

    @PostMapping("/systemPrompt")
    public String systemPrompt(@RequestBody String userPrompt) {
        return promptLevelsService.askWithSystemPrompt(userPrompt);
    }
}

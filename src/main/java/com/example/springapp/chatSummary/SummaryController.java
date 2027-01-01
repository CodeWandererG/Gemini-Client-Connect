package com.example.springapp.chatSummary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class SummaryController {

    @Autowired
    SummaryService summaryService;

    @PostMapping("/summary")
    public String summarize(@RequestBody String message){
        return summaryService.getSummary(message);
    }
}

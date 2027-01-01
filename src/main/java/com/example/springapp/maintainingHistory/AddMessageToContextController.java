package com.example.springapp.maintainingHistory;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AddMessageToContextController {

    @Autowired
    private AddMessageToContextService addMessageToContextService;

    @PostMapping("/passMessage")
    public String passMessage(@RequestBody String message){
        return addMessageToContextService.addMessage(message);
    }
}

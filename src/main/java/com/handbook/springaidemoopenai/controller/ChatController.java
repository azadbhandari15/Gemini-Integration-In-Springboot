package com.handbook.springaidemoopenai.controller;

import com.handbook.springaidemoopenai.ChatResponseFromModel;
import com.handbook.springaidemoopenai.service.SpringAIService;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final SpringAIService springAIService;

    public ChatController(SpringAIService springAIService) {
        this.springAIService = springAIService;
    }

//    @GetMapping
//    public String getResponse(@RequestParam("query")String query){
//        return springAIService.query(query);
//    }

    @GetMapping("/api/google-gemini/chat")
    public ChatResponseFromModel chat(@RequestBody String message){
        return new ChatResponseFromModel(springAIService.chat(message));
    }
}

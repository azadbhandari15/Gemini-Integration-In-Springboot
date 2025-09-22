package com.handbook.springaidemoopenai.service;



import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SpringAIService {


    private final ChatClient chatClient;

    public SpringAIService(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

//    private final ChatModel client;

//    @Value("${spring.ai.openai.api-key}")
//    private String apiKey;

//    @Value("${spring.ai.openai.image.base-url}")
//    private String apiUrl;

//    public SpringAIService(ChatModel client) {
//        this.client = client;
//    }
//
//    public String query(String query){
//        PromptTemplate promptTemplate=new PromptTemplate("{query}");
//        Message message=promptTemplate.createMessage(Map.of("query",query));
//
//        Prompt prompt=new Prompt(message);
//        Generation generation=client.call(prompt).getResult();
//        return generation.getOutput().getText();
//    }

    public String chat(String message){
        return this.chatClient.prompt().user(message).call().content();

    }



}

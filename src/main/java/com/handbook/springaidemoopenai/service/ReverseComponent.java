package com.handbook.springaidemoopenai.service;

import org.springframework.stereotype.Component;

@Component
public class ReverseComponent implements Chainable{
    @Override
    public String execute(String input) {
        return new StringBuilder(input).reverse().toString();
    }
}

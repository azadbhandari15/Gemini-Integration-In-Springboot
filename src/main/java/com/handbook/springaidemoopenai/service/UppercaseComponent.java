package com.handbook.springaidemoopenai.service;

public class UppercaseComponent implements Chainable{
    @Override
    public String execute(String input) {
        return input.toUpperCase();
    }
}

package com.siva.aiassistant.dto;

public class EmbedPart {

    private String text;

    public EmbedPart() {
    }

    public EmbedPart(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
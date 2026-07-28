package com.siva.aiassistant.dto;

public class EmbedRequest {

    private EmbedContent content;

    public EmbedRequest() {
    }

    public EmbedRequest(EmbedContent content) {
        this.content = content;
    }

    public EmbedContent getContent() {
        return content;
    }

    public void setContent(EmbedContent content) {
        this.content = content;
    }
}
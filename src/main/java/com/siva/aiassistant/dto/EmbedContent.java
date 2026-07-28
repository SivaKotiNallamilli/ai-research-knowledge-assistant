package com.siva.aiassistant.dto;

import java.util.List;

public class EmbedContent {

    private List<EmbedPart> parts;

    public EmbedContent() {
    }

    public EmbedContent(List<EmbedPart> parts) {
        this.parts = parts;
    }

    public List<EmbedPart> getParts() {
        return parts;
    }

    public void setParts(List<EmbedPart> parts) {
        this.parts = parts;
    }
}
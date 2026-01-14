package com.example.whatsapp.dto;

public class MessageDto {

    private String message_id;
    private String from;
    private String to;
    private String ts;
    private String text;

    public MessageDto(String message_id, String from, String to, String ts, String text) {
        this.message_id = message_id;
        this.from = from;
        this.to = to;
        this.ts = ts;
        this.text = text;
    }

    public String getMessage_id() {
        return message_id;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public String getTs() {
        return ts;
    }

    public String getText() {
        return text;
    }
}

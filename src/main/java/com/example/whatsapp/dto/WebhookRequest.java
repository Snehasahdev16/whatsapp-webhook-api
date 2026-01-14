package com.example.whatsapp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class WebhookRequest {

    @NotBlank
    public String message_id;

    @JsonProperty("from")
    @Pattern(regexp = "^\\+\\d+$")
    public String from;

    @Pattern(regexp = "^\\+\\d+$")
    public String to;

    @Pattern(regexp = ".*Z$")
    public String ts;

    @Size(max = 4096)
    public String text;
}


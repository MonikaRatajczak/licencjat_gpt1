package com.example.servicerequestmanagement.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateCommentRequestDto {

    @NotBlank(message = "Content is required")
    @Size(max = 3000, message = "Content must be at most 3000 characters")
    private String content;

    public CreateCommentRequestDto() {}
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}

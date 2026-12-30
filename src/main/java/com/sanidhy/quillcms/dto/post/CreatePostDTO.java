package com.sanidhy.quillcms.dto.post;

import com.sanidhy.quillcms.entity.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreatePostDTO {
    @NotBlank
    @Size(max = 10000)
    private String body;

    public String getBody() {
        return this.body;
    }

    public void setBody(String body) {
            this.body = body;
        }
}

package com.sanidhy.quillcms.dto.post;

import com.sanidhy.quillcms.entity.User;

public class UpdatePostDTO {
    @Size(min = 1, max = 10000)
    private String body;

    public String getBody() {
        return this.body;
    }

    public void setBody(String body) {
        this.body = body;
    }
}

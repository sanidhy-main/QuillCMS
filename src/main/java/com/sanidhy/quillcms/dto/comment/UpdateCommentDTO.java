package com.sanidhy.quillcms.dto.comment;

public class UpdateCommentDTO {
    @Size(min = 1, max = 5000)
    private String body;

    public String getBody() {
        return this.body;
    }

    public void setBody(String body) {
        this.body = body;
    }
}

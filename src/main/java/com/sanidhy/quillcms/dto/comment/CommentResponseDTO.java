package com.sanidhy.quillcms.dto.comment;

public class CommentResponseDTO {
    private long id;
    private String body;
    private int likes;

    public long getCommentId() {
        return this.id;
    }
    public String getBody() {
        return this.body;
    }
    public int getLikes() {
        return likes;
    }

    public void setBody(String body) {
        this.body = body;
    }
    public void setCommentId(long id) {
        this.id = id;
    }
    public void setLikes(int likes) {
        this.likes = likes;
    }
}

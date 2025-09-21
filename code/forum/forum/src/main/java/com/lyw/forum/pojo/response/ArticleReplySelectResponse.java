package com.lyw.forum.pojo.response;

import lombok.Data;

import java.util.Date;


@Data
public class ArticleReplySelectResponse {
    private Integer id;
    private Integer articleId;
    private Integer postUserId;
    private Integer replyId;
    private Integer replyUserId;
    private String content;
    private Integer likeCount;
    private UserSelectResponse user;
    private Date createTime;


}

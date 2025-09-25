package com.lyw.forum.pojo.response;

import lombok.Data;

import java.util.Date;

@Data
public class ArticleSelectResponse {
    private Integer id;
    private Integer userId;
    private String title;
    private Integer visitCount;
    private Integer replyCount;
    private Integer likeCount;
    private Byte deleteState;
    private Date createTime;
    private Date updateTime;
    private String content;
    private UserSelectResponse user;
    private BoardSelectResponse board;

}

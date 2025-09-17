package com.lyw.forum.pojo.request;

import lombok.Data;


@Data
public class ArticleCreateRequest {
    private Long id;
    private Long boardId;
    private Long userId;
    private String title;
    private Integer replyCount;
    private String content;
}

package com.lyw.forum.pojo.request;

import lombok.Data;


@Data
public class ArticleCreateRequest {
    private Integer id;
    private Integer boardId;
    private Integer userId;
    private String title;
    private String content;
}

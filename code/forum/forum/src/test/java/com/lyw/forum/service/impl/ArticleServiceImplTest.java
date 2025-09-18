package com.lyw.forum.service.impl;

import com.lyw.forum.pojo.request.ArticleCreateRequest;
import com.lyw.forum.service.IArticleService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ArticleServiceImplTest {

    @Resource
    private IArticleService articleService;

    @Test
    @Transactional
    void creat() {
        ArticleCreateRequest articleCreateRequest = new ArticleCreateRequest();
        articleCreateRequest.setBoardId(1);
        articleCreateRequest.setUserId(1);
        articleCreateRequest.setTitle("测试帖子");
        articleCreateRequest.setContent("测试帖子内容");
        articleService.creat(articleCreateRequest);

        System.out.println("发帖成功");
    }
}
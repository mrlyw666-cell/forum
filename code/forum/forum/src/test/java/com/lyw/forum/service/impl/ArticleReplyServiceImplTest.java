package com.lyw.forum.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lyw.forum.pojo.request.ArticleReplyCreateRequest;
import com.lyw.forum.pojo.response.ArticleReplySelectResponse;
import com.lyw.forum.service.IArticleReplyService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class ArticleReplyServiceImplTest {

    @Resource
    private IArticleReplyService articleReplyService;

    @Resource
    private ObjectMapper objectMapper;

    @Test
    void creat() {
        ArticleReplyCreateRequest articleReplyCreateRequest = new ArticleReplyCreateRequest();
        articleReplyCreateRequest.setArticleId(1);
        articleReplyCreateRequest.setPostUserId(1);
        articleReplyCreateRequest.setContent("测试回复");

        articleReplyService.creat(articleReplyCreateRequest);
        System.out.println("回复成功");
    }

    @Test
    void selectByArticleId() throws JsonProcessingException {
        List<ArticleReplySelectResponse> articleReplySelectResponses = articleReplyService.selectByArticleId(1);
        System.out.println(objectMapper.writeValueAsString(articleReplySelectResponses));
    }
}
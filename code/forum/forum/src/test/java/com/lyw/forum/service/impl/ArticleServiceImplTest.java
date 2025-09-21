package com.lyw.forum.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lyw.forum.pojo.request.ArticleCreateRequest;
import com.lyw.forum.pojo.request.ArticleUpdateRequest;
import com.lyw.forum.pojo.response.ArticleSelectResponse;
import com.lyw.forum.service.IArticleService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@SpringBootTest
class ArticleServiceImplTest {

    @Resource
    private IArticleService articleService;

    @Resource
    private ObjectMapper objectMapper;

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

    @Test
    void selectAll() throws JsonProcessingException {
        //调用service查询结果
        List<ArticleSelectResponse> articleSelectResponses = articleService.selectAll();

        //转换成json并且打印
        System.out.println(objectMapper.writeValueAsString(articleSelectResponses));
    }

    @Test
    void selectAllByBoardId() throws JsonProcessingException {
        List<ArticleSelectResponse> articleSelectResponses = articleService.selectAllByBoardId(2);
        System.out.println(objectMapper.writeValueAsString(articleSelectResponses));
    }

    @Test
    void selectDetailById() throws JsonProcessingException {
        ArticleSelectResponse articleSelectResponse = articleService.selectDetailById(1);
        System.out.println(objectMapper.writeValueAsString(articleSelectResponse));
    }

    @Test
    @Transactional
    void modify() {
        ArticleUpdateRequest articleUpdateRequest = new ArticleUpdateRequest();
        articleUpdateRequest.setId(1);
        articleUpdateRequest.setTitle("测试修改帖子");
        articleUpdateRequest.setContent("测试修改帖子内容");
        articleService.modify(articleUpdateRequest);
        System.out.println("修改成功");
    }

    @Test
    void selectById() throws JsonProcessingException {
        ArticleSelectResponse articleSelectResponse = articleService.selectById(1);
        System.out.println(objectMapper.writeValueAsString(articleSelectResponse));
    }

    @Test
    @Transactional
    void thumbsUpById() {
        articleService.thumbsUpById(1);
        System.out.println("点赞成功");
    }

    @Test
    @Transactional
    void deleteById() {
        articleService.deleteById(1);
        System.out.println("删除成功");
    }

    @Test
    @Transactional
    void addOneReplyCountById() {
        articleService.addOneReplyCountById(1);
        System.out.println("回复数加1成功");
    }

    @Test
    void selectByUserId() throws JsonProcessingException {
        List<ArticleSelectResponse> articleSelectResponses = articleService.selectByUserId(1);
        System.out.println(objectMapper.writeValueAsString(articleSelectResponses));
    }
}
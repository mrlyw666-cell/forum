package com.lyw.forum.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lyw.forum.pojo.request.MessageCreateRequest;
import com.lyw.forum.pojo.response.MessageSelectResponse;
import com.lyw.forum.service.IMessageService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class MessageServiceImplTest {

    @Resource
    private IMessageService messageService;

    @Resource
    private ObjectMapper objectMapper;

    @Test
    void create() {
        MessageCreateRequest messageCreateRequest = new MessageCreateRequest();
        messageCreateRequest.setPostUserId(1);
        messageCreateRequest.setReceiveUserId(8);
        messageCreateRequest.setContent("测试");

        messageService.create(messageCreateRequest);
        System.out.println("成功");
    }

    @Test
    void selectUnreadCount() {
        Integer integer = messageService.selectUnreadCount(8);
        System.out.println(integer);
    }

    @Test
    void selectByReceiveUserIdAfter() throws JsonProcessingException {
        List<MessageSelectResponse> messageSelectResponses = messageService.selectByReceiveUserId(8);
        System.out.println(objectMapper.writeValueAsString(messageSelectResponses));
    }

    @Test
    void updateStateById() {
        messageService.updateStateById(1, (byte) 1);
        System.out.println("更新成功");
    }


    @Test
    void selectById() throws JsonProcessingException {
        MessageSelectResponse messageSelectResponse = messageService.selectById(1);
        System.out.println(objectMapper.writeValueAsString(messageSelectResponse));
    }

    @Test
    void reply() {
        MessageCreateRequest messageCreateRequest = new MessageCreateRequest();
        messageCreateRequest.setPostUserId(8);
        messageCreateRequest.setReceiveUserId(1);
        messageCreateRequest.setContent("测试");

        messageService.reply(1, messageCreateRequest);
        System.out.println("回复成功");
    }
}
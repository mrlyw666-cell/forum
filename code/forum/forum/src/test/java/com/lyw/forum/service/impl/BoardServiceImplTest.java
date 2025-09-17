package com.lyw.forum.service.impl;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BoardServiceImplTest {

    @Autowired
    private BoardServiceImpl boardService;

    @Test
    void selectByNum() {
        System.out.println(boardService.selectByNum(9).toString());
    }
}
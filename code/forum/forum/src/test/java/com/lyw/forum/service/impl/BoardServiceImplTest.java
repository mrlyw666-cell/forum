package com.lyw.forum.service.impl;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
class BoardServiceImplTest {

    @Autowired
    private BoardServiceImpl boardService;

    @Test
    void selectByNum() {
        System.out.println(boardService.selectByNum(9).toString());
    }

    @Test
    @Transactional
    void addOneArticleCountById() {
        boardService.addOneArticleCountById(1);
        System.out.println("更新成功");
    }

    @Test
    @Transactional
    void subOneArticleCountById() {
        boardService.subOneArticleCountById(1);
        System.out.println("更新成功");
    }
}
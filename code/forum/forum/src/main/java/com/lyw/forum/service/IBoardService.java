package com.lyw.forum.service;

import com.lyw.forum.pojo.response.BoardSelectResponse;

import java.util.List;

public interface IBoardService {

    /**
     * 查询n条记录
     * @param num 要查询的条数
     * @return
     */
    List<BoardSelectResponse> selectByNum(Integer num);
}

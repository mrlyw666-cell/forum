package com.lyw.forum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.lyw.forum.common.utils.BeanTransUtils;
import com.lyw.forum.mapper.BoardMapper;
import com.lyw.forum.pojo.dataobject.Board;
import com.lyw.forum.pojo.response.BoardSelectResponse;
import com.lyw.forum.service.IBoardService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoardServiceImpl implements IBoardService {

    @Resource
    private BoardMapper boardMapper;

    @Override
    public List<BoardSelectResponse> selectByNum(Integer num) {
        //查询数据库信息
        // 2. 使用LambdaQueryWrapper确保类型安全
        LambdaQueryWrapper<Board> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Board::getState, 0)
                .eq(Board::getDeleteState, 0)
                .orderByAsc(Board::getSort);

        Page<Board> page = new Page<>(1, num);
        List<Board> boards = boardMapper.selectPage(page, queryWrapper).getRecords();

        List<BoardSelectResponse> boardResponses = BeanTransUtils.transBoard(boards);

        return boardResponses;
    }
}

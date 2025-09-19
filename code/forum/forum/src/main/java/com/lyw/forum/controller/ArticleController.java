package com.lyw.forum.controller;

import com.lyw.forum.common.enums.ResultCode;
import com.lyw.forum.pojo.request.ArticleCreateRequest;
import com.lyw.forum.pojo.response.AppResult;
import com.lyw.forum.pojo.response.ArticleSelectResponse;
import com.lyw.forum.pojo.response.BoardSelectResponse;
import com.lyw.forum.pojo.response.UserSelectResponse;
import com.lyw.forum.service.IArticleService;
import com.lyw.forum.service.IBoardService;
import com.lyw.forum.service.IUserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author lyw
 */

@Slf4j
@RestController
@RequestMapping("/article")
public class ArticleController {

    @Resource
    private IArticleService articleService;

    @Resource
    private IBoardService boardService;

    @Resource
    private IUserService userService;

    /**
     * 发布帖子
     * @param articleCreateRequest 帖子信息
     * @return
     */
    @RequestMapping("/create")
    public AppResult create(@Validated @RequestBody ArticleCreateRequest articleCreateRequest, HttpServletRequest request) {
        //获取板块用户的id
        String id = request.getHeader("id");

        if (id == null || !StringUtils.hasLength(id)) {
            //打印日志
            log.error(ResultCode.FAILED_USER_NOT_EXISTS.toString());
            //返回响应
            return AppResult.fail(ResultCode.FAILED_USER_NOT_EXISTS);
        }

        //根据用户id查询用户信息
        UserSelectResponse userSelectResponse = userService.selectById(Integer.parseInt(id));

        //校验用户是否被禁言
        if (userSelectResponse.getState() == 1) {
            //用户已禁言
            return AppResult.fail(ResultCode.FAILED_USER_BANNED);
        }

        //板块校验
        BoardSelectResponse boardSelectResponse = boardService.selectById(articleCreateRequest.getBoardId());

        if (boardSelectResponse == null || boardSelectResponse.getState() == 1 || boardSelectResponse.getDeleteState() == 1) {
            //打印日志
            log.error(ResultCode.FAILED_BOARD_BANNED.toString());
            //返回响应
            return AppResult.fail(ResultCode.FAILED_BOARD_BANNED);
        }

        //设置发帖人id
        articleCreateRequest.setUserId(userSelectResponse.getId());

        //调用service
        articleService.creat(articleCreateRequest);

        //返回结果
        return AppResult.success();

    }

    /**
     * 查询所有帖子
     * @return
     */
    @RequestMapping("/getAllByBoardId")
    public AppResult<List<ArticleSelectResponse>> getAllByBoardId(@RequestParam(value = "boardId", required = false) Integer boardId) {
        //定义返回集合
        List<ArticleSelectResponse> articleSelectResponses;

        if (boardId == null) {
            //查询所有
            articleSelectResponses = articleService.selectAll();
        } else {
            //查询指定板块
            articleSelectResponses = articleService.selectAllByBoardId(boardId);
        }

        //判断结果是否为空
        if (articleSelectResponses == null) {
            //如果为空, 就创建空集合
            articleSelectResponses = List.of();
        }

        //响应结果
        return AppResult.success(articleSelectResponses);

    }

    /**
     * 获取帖子详情
     * @param id 帖子id
     * @return
     */
    @RequestMapping("/getDetailById")
    public AppResult<ArticleSelectResponse> getDetailById(@NotNull(message = "帖子id不能为空") Integer id) {
        //调用service 获取帖子详情
        ArticleSelectResponse articleSelectResponse = articleService.selectDetailById(id);

        //判断结果是否为空
        if (articleSelectResponse == null) {
            //打印日志
            log.error(ResultCode.FAILED_ARTICLE_NOT_EXISTS.toString());
            //返回响应
            return AppResult.fail(ResultCode.FAILED_ARTICLE_NOT_EXISTS);
        }

        //返回结果
        return AppResult.success(articleSelectResponse);
    }
}

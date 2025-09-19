package com.lyw.forum.service.impl;

import com.lyw.forum.common.enums.ResultCode;
import com.lyw.forum.common.exception.ApplicationException;
import com.lyw.forum.common.utils.BeanTransUtils;
import com.lyw.forum.common.utils.SetDefaultUtils;
import com.lyw.forum.mapper.ArticleMapper;
import com.lyw.forum.pojo.dataobject.Article;
import com.lyw.forum.pojo.request.ArticleCreateRequest;
import com.lyw.forum.pojo.response.AppResult;
import com.lyw.forum.pojo.response.ArticleSelectResponse;
import com.lyw.forum.service.IArticleService;
import com.lyw.forum.service.IBoardService;
import com.lyw.forum.service.IUserService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class ArticleServiceImpl implements IArticleService {

    @Resource
    private ArticleMapper articleMapper;

    @Resource
    private IUserService userService;

    @Resource
    private IBoardService boardService;

    @Override
    public void creat(ArticleCreateRequest articleCreateRequest) {
        //转化
        Article articleRequest = BeanTransUtils.transArticleCreateRequest(articleCreateRequest);

        //设置默认值 减少数据库性能的开销
        Article article = SetDefaultUtils.setArticleRequestDefault(articleRequest);

        //写入数据库
        int result = articleMapper.insert(article);
        if (result <= 0) {
            //打印日志
            log.error(ResultCode.FAILED_CREATE.toString());
            //抛出异常
            throw new ApplicationException(AppResult.fail(ResultCode.FAILED_CREATE));
        }

        try {
            //更新用户的发帖数量
            userService.addOneArticleCountById(article.getUserId());
        } catch (ApplicationException e) {
            log.error(ResultCode.FAILED_USER_ARTICLE_COUNT.toString());
            throw new ApplicationException(AppResult.fail(ResultCode.FAILED_USER_ARTICLE_COUNT));
        }

        try {
            //更新板块的帖子数量
            boardService.addOneArticleCountById(article.getBoardId());
        } catch (ApplicationException e) {
            log.error(ResultCode.FAILED_BOARD_ARTICLE_COUNT.toString());
            throw new ApplicationException(AppResult.fail(ResultCode.FAILED_BOARD_ARTICLE_COUNT));
        }

        // 打印日志
        log.info(ResultCode.SUCCESS.toString() + ", user id = " + article.getUserId()
                + ", board id = " + article.getBoardId() + ", article id = "+article.getId() + "发帖成功");
    }

    @Override
    public List<ArticleSelectResponse> selectAll() {

        //调用mapper查询结果
        List<Article> articles = articleMapper.selectAll();

        //转换结果
        List<ArticleSelectResponse> articleSelectResponses = BeanTransUtils.transArticle(articles);

        //返回结果
        return articleSelectResponses;

    }

}

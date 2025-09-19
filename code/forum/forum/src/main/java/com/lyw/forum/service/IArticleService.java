package com.lyw.forum.service;

import com.lyw.forum.pojo.request.ArticleCreateRequest;
import com.lyw.forum.pojo.response.ArticleSelectResponse;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface IArticleService {

    @Transactional //当前方法中的执行过程会被事务所管理
    void creat(ArticleCreateRequest articleCreateRequest);

    /**
     * 查询所有帖子 不包含content
     * @return 帖子列表
     */
    List<ArticleSelectResponse> selectAll();

}

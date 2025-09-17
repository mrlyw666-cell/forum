package com.lyw.forum.service;

import com.lyw.forum.pojo.request.ArticleCreateRequest;
import org.springframework.transaction.annotation.Transactional;

public interface IArticleService {

    @Transactional //当前方法中的执行过程会被事务所管理
    void creat(ArticleCreateRequest articleCreateRequest);

}

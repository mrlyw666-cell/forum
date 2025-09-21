package com.lyw.forum.service;

import com.lyw.forum.pojo.request.ArticleCreateRequest;
import com.lyw.forum.pojo.request.ArticleUpdateRequest;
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

    /**
     * 根据板块id查询所有帖子 不包含content
     * @param id 板块id
     * @return
     */
    List<ArticleSelectResponse> selectAllByBoardId(Integer id);

    /**
     * 查询帖子详情
     * @param id 帖子id
     * @return 帖子详情
     */
    ArticleSelectResponse selectDetailById(Integer id);

    /**
     * 编辑帖子
     * @param articleUpdateRequest 帖子信息 帖子id 帖子标题 帖子正文
     */
    void modify(ArticleUpdateRequest articleUpdateRequest);

    /**
     * 查询帖子
     * @param id 帖子id
     */
    ArticleSelectResponse selectById(Integer id);

    /**
     * 点赞
     * @param id 帖子id
     */
    void thumbsUpById(Integer id);

    /**
     * 删除帖子
     * @param id 帖子id
     */
    @Transactional //当前方法中的执行过程会被事务所管理
    void deleteById(Integer id);


    /**
     * 帖子回复数 + 1
     * @param id 帖子id
     */
    void addOneReplyCountById(Integer id);

    /**
     * 根据用户id查询帖子
     * @param id
     * @return
     */
    List<ArticleSelectResponse> selectByUserId(Integer id);
}

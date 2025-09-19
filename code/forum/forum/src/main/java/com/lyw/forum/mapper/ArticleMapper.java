package com.lyw.forum.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lyw.forum.pojo.dataobject.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {

    /**
     * 查询所有帖子 不包含content
     * @return 帖子列表
     */
    @Select({
            "SELECT",
            "    u.id AS u_id,",
            "    u.avatar_url AS u_avatar_url,",
            "    u.nickname AS u_nickname,",
            "    a.id,",
            "    a.board_id,",
            "    a.user_id,",
            "    a.title,",
            "    a.visit_count,",
            "    a.reply_count,",
            "    a.like_count,",
            "    a.state,",
            "    a.create_time,",
            "    a.update_time",
            "FROM t_article a, t_user u",
            "WHERE a.user_id = u.id",
            "    AND a.delete_state = 0",
            "ORDER BY a.create_time DESC",
            "LIMIT 100"
    })
    @Results({
            // 文章主表字段映射
            @Result(property = "id", column = "id"),
            @Result(property = "boardId", column = "board_id"),
            @Result(property = "userId", column = "user_id"),
            @Result(property = "title", column = "title"),
            @Result(property = "visitCount", column = "visit_count"),
            @Result(property = "replyCount", column = "reply_count"),
            @Result(property = "likeCount", column = "like_count"),
            @Result(property = "state", column = "state"),
            @Result(property = "createTime", column = "create_time"),
            @Result(property = "updateTime", column = "update_time"),

            // 用户对象字段映射 (使用完整路径)
            @Result(property = "user.id", column = "u_id"),
            @Result(property = "user.avatarUrl", column = "u_avatar_url"),
            @Result(property = "user.nickname", column = "u_nickname")
    })
    List<Article> selectAll();

}

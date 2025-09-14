package com.lyw.forum.pojo.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
@Data
@TableName("t_article_reply")
public class ArticleReply {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long articleId;
    private Long postUserId;
    private Long replyId;
    private Long replyUserId;
    private String content;
    private Integer likeCount;
    private Byte state;
    private Byte deleteState;
    private Date createTime;
    private Date updateTime;

}
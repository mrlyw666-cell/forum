package com.lyw.forum.pojo.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.lyw.forum.pojo.response.UserSelectResponse;
import lombok.Data;

import java.util.Date;

@Data
@TableName("t_message")
public class Message {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private Integer postUserId;
    private Integer receiveUserId;
    private String content;
    private Byte state;
    private Byte deleteState;
    private Date createTime;
    private Date updateTime;
    @TableField(exist = false)
    private UserSelectResponse postUser;
}
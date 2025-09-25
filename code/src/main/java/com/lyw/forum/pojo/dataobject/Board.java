package com.lyw.forum.pojo.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("t_board")
public class Board {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private Integer articleCount;
    private Integer sort;
    private Byte state;
    private Byte deleteState;
    private Date createTime;
    private Date updateTime;

}
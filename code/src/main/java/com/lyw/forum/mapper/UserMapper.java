package com.lyw.forum.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lyw.forum.pojo.dataobject.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {

}

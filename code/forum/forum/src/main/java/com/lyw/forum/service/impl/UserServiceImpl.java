package com.lyw.forum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lyw.forum.common.enums.ResultCode;
import com.lyw.forum.common.exception.ApplicationException;
import com.lyw.forum.common.utils.BeanTransUtils;
import com.lyw.forum.common.utils.MD5Utils;
import com.lyw.forum.common.utils.UUIDUtil;
import com.lyw.forum.mapper.UserMapper;
import com.lyw.forum.pojo.dataobject.User;
import com.lyw.forum.pojo.request.UserRequest;
import com.lyw.forum.pojo.response.AppResult;
import com.lyw.forum.service.IUserService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Date;

@Slf4j
@Service
public class UserServiceImpl implements IUserService {

    @Resource
    private UserMapper userMapper;

    @Override
    public void createNormalUser(UserRequest userRequest) {
        //1.非空校验
        if (userRequest == null || !StringUtils.hasLength(userRequest.getUsername())) {
            //打印日志
            log.error("用户名不能为空");
            //抛出异常
            throw new ApplicationException(AppResult.fail(ResultCode.FAILED_PARAMS_VALIDATE));
        }

        //2.按照用户名查询用户信息
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(User::getUsername, userRequest.getUsername());
        User existUser = userMapper.selectOne(queryWrapper);

        //2.1 判断用户是否存在
        if (existUser != null) {
            //打印日志
            log.error("用户已存在");
            //抛出异常
            throw new ApplicationException(AppResult.fail(ResultCode.FAILED_USER_EXISTS));
        }

        //3.新增用户, 设置默认值(减少数据库的压力)
        User user = BeanTransUtils.transUser(userRequest);
        user.setGender((byte) 2);
        user.setArticleCount(0);
        user.setIsAdmin((byte) 0);
        user.setState((byte) 0);
        user.setDeleteState((byte) 0);

        //当前日期
        Date now = new Date();
        user.setCreateTime(now);
        user.setUpdateTime(now);

        //4.处理密码
        //4.1.生成盐
        String salt = UUIDUtil.UUID_32();
        //4.2.密码加密
        String encryptPassword = MD5Utils.md5Salt(user.getPassword(), salt);
        //4.3.设置密码和盐
        user.setPassword(encryptPassword);
        user.setSalt(salt);

        //5.插入用户
        int row = userMapper.insert(user);

        if (row != 1) {
            //打印日志
            log.error(ResultCode.FAILED_CREATE.toString());
            //抛出异常
            throw new ApplicationException(AppResult.fail(ResultCode.FAILED_CREATE));
        }

        //打印日志
        log.info("用户创建成功, username: " + user.getUsername());

    }

}

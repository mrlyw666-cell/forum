package com.lyw.forum.service.impl;

import com.lyw.forum.common.utils.MD5Utils;
import com.lyw.forum.common.utils.UUIDUtil;
import com.lyw.forum.pojo.request.ModifyPasswordRequest;
import com.lyw.forum.pojo.request.UserModifyRequest;
import com.lyw.forum.pojo.request.UserRegisterRequest;
import com.lyw.forum.service.IUserService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;


@SpringBootTest
class UserServiceImplTest {

    @Resource
    private IUserService userService;

    @Test
    void createNormalUser() {
        //构造user对象
        UserRegisterRequest userRegisterRequest = new UserRegisterRequest();
        userRegisterRequest.setUsername("test");

        //定义一个原始密码
        String password = "123456";
        //生成盐
        String salt = UUIDUtil.UUID_32();
        //生成密码的密文
        String md5Password = MD5Utils.md5Salt(password, salt);
        //设置加密后的密码
        userRegisterRequest.setPassword(md5Password);
        //设置昵称
        userRegisterRequest.setNickname("测试用户");
        //调用service层方法
        userService.createNormalUser(userRegisterRequest);

    }

    @Test
    @Transactional
    void addOneArticleCountById() {
        userService.addOneArticleCountById(1);
        System.out.println("更新成功");
    }

    @Test
    @Transactional
    void subOneArticleCountById() {
        userService.subOneArticleCountById(1);
        System.out.println("更新成功");
    }

    @Test
    void modifyUserInfo() {
        UserModifyRequest userModifyRequest = new UserModifyRequest();
        userModifyRequest.setId(1);
        userModifyRequest.setUsername("test11");
        userModifyRequest.setNickname("测试用户1");
        userModifyRequest.setEmail("qq@qq.com1");
        userModifyRequest.setGender((byte)1);
        userModifyRequest.setPhoneNum("12345678901");
        userModifyRequest.setRemark("测试简介");

        userService.modifyUserInfo(userModifyRequest);
    }

    @Test
    void modifyPassword() {
        ModifyPasswordRequest modifyPasswordRequest = new ModifyPasswordRequest();
        modifyPasswordRequest.setId(8);
        modifyPasswordRequest.setOldPassword("1234567");
        modifyPasswordRequest.setNewPassword("123456");
        userService.modifyPassword(modifyPasswordRequest);
    }
}
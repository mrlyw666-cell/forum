package com.lyw.forum.service;

import com.lyw.forum.pojo.request.UserRequest;

public interface IUserService {

    /**
     * 创建一个普通用户
     */
    void createNormalUser(UserRequest userRequest);
}

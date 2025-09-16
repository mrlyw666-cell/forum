package com.lyw.forum.common.utils;

import com.lyw.forum.pojo.dataobject.User;
import com.lyw.forum.pojo.request.UserRegisterRequest;
import org.junit.jupiter.api.Test;

class BeanTransUtilsTest {

    @Test
    void transUser() {
        UserRegisterRequest userRegisterRequest = new UserRegisterRequest();
        userRegisterRequest.setUsername("lyw");
        userRegisterRequest.setNickname("lyw");
        userRegisterRequest.setPassword("123456");
        userRegisterRequest.setRepeatPassword("123456");

        User user = BeanTransUtils.transUser(userRegisterRequest);
        System.out.println(user);
    }
}
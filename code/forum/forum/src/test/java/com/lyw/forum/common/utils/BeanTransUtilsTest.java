package com.lyw.forum.common.utils;

import com.lyw.forum.pojo.dataobject.User;
import com.lyw.forum.pojo.request.UserRequest;
import org.junit.jupiter.api.Test;

class BeanTransUtilsTest {

    @Test
    void transUser() {
        UserRequest userRequest = new UserRequest();
        userRequest.setUsername("lyw");
        userRequest.setNickname("lyw");
        userRequest.setPassword("123456");
        userRequest.setSalt("123456");
        userRequest.setRepeatPassword("123456");

        User user = BeanTransUtils.transUser(userRequest);
        System.out.println(user);
    }
}
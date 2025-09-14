package com.lyw.forum.common.utils;


import com.lyw.forum.common.enums.ResultCode;
import com.lyw.forum.common.exception.ApplicationException;
import com.lyw.forum.pojo.dataobject.User;
import com.lyw.forum.pojo.request.UserRequest;
import com.lyw.forum.pojo.response.AppResult;
import org.springframework.beans.BeanUtils;

public class BeanTransUtils {

    public static User transUser(UserRequest userRequest) {
        if (userRequest == null){
            throw new ApplicationException(AppResult.fail(ResultCode.FAILED_PARAMS_VALIDATE));
        }

        User user = new User();
        BeanUtils.copyProperties(userRequest, user);
        return user;
    }
}

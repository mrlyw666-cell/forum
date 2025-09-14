package com.lyw.forum.controller;

import com.lyw.forum.common.enums.ResultCode;
import com.lyw.forum.pojo.request.UserRequest;
import com.lyw.forum.pojo.response.AppResult;
import com.lyw.forum.service.IUserService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private IUserService UserServiceImpl;

    @RequestMapping("/register")
    public AppResult register(@RequestBody @Validated UserRequest userRequest) {
        //校验两次密码是否输入的相同
        if (!userRequest.getPassword().equals(userRequest.getRepeatPassword())) {
            //打印日志
            log.error(ResultCode.FAILED_TWO_PWD_NOT_SAME.toString());
            //返回错误信息
            return AppResult.fail(ResultCode.FAILED_TWO_PWD_NOT_SAME);
        }

        //调用业务逻辑
        UserServiceImpl.createNormalUser(userRequest);

        return AppResult.success();
    }
}

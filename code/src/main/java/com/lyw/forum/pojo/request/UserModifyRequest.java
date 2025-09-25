package com.lyw.forum.pojo.request;

import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class UserModifyRequest {
    @Min(value = 1, message = "用户id不能小于1")
    private Integer id;
    private String username;
    private String password;
    private String nickname;
    private String phoneNum;
    private String email;
    private Byte gender;
    private String salt;
    private String remark;
}

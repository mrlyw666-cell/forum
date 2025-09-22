package com.lyw.forum.pojo.request;

import lombok.Data;

@Data
public class UserModifyRequest {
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

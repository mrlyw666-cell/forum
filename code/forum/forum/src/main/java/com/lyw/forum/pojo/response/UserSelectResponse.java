package com.lyw.forum.pojo.response;

import lombok.Data;

@Data
public class UserSelectResponse {
    private Integer id;
    private String username;
    private String nickname;
    private String phoneNum;
    private String email;
    private Byte gender;
    private String avatarUrl;
    private Byte isAdmin;
    private Byte state;

}

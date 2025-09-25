package com.lyw.forum.pojo.response;

import lombok.Data;


@Data
public class MessageSelectResponse {
    private Integer id;
    private Integer postUserId;
    private Integer receiveUserId;
    private String content;
    private Byte state;
    private Byte deleteState;
    private UserSelectResponse postUser;
}

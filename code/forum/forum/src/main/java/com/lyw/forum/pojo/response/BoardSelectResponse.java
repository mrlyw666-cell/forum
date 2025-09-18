package com.lyw.forum.pojo.response;

import lombok.Data;

@Data
public class BoardSelectResponse {
    private Integer id;
    private String name;
    private Integer articleCount;
    private Integer sort;
    private Byte state;
    private Byte deleteState;

}

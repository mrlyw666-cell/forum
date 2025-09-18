package com.lyw.forum.pojo.request;

import lombok.Data;


@Data
public class BoardSelectResponse {
    private String name;
    private Integer articleCount;
    private Integer sort;
    private Byte state;
    private Byte deleteState;
}

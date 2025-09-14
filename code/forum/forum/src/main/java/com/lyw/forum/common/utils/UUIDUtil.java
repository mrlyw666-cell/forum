package com.lyw.forum.common.utils;


import java.util.UUID;

/**
 * @author lyw
 */
public class UUIDUtil {

    /**
     * 获取一个标准的UUID
     * @return
     */
    public static String UUID_36() {
        return UUID.randomUUID().toString();
    }

    /**
     * 获取一个32位UUID
     * @return
     */
    public static String UUID_32() {
        return UUID.randomUUID().toString().replace("-", "");
    }

}

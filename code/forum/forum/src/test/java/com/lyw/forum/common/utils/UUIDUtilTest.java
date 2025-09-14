package com.lyw.forum.common.utils;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UUIDUtilTest {

    @Test
    void UUID_36() {
        System.out.println(UUID.randomUUID().toString());
    }

    @Test
    void UUID_32() {
        System.out.println(UUID.randomUUID().toString().replace("-", ""));
    }
}
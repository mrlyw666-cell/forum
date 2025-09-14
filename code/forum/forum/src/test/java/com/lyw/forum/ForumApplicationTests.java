package com.lyw.forum;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@SpringBootTest
class ForumApplicationTests {

    @Resource
    private DataSource dataSource;

    @Test
    void contextLoads() {
        System.out.println("基于spring的论坛系统-前后端分离");
    }

    @Test
    void testConnection() throws SQLException {
        System.out.println("dataSource: " + dataSource.getClass());

        Connection connection = dataSource.getConnection();
        System.out.println("connection: " + connection);
        connection.close();
    }

}

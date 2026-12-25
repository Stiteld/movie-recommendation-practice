package com.example.movie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.net.ServerSocket;

@SpringBootApplication
public class MovieApplication {

    // 首选端口；被占用时依次向后寻找空闲端口
    private static final int PREFERRED_PORT = 8090;
    private static final int MAX_PORT = 8095;

    public static void main(String[] args) {
        int port = pickAvailablePort(PREFERRED_PORT, MAX_PORT);
        if (port != PREFERRED_PORT) {
            // 系统属性优先级高于 application.properties，可覆盖其中的 server.port
            System.setProperty("server.port", String.valueOf(port));
            System.out.println("端口 " + PREFERRED_PORT + " 已被其他程序占用，自动改用端口 " + port);
        }
        SpringApplication.run(MovieApplication.class, args);
        System.out.println("启动成功 请访问：http://localhost:" + port);
    }

    // 在 [from, to] 范围内返回第一个可以绑定的端口
    private static int pickAvailablePort(int from, int to) {
        for (int port = from; port <= to; port++) {
            try (ServerSocket socket = new ServerSocket(port)) {
                return port;
            } catch (IOException occupied) {
                // 当前端口被占用，继续尝试下一个
            }
        }
        // 全部被占用时仍返回首选端口，让 Spring Boot 给出明确的启动报错
        return from;
    }
}
package com.kernel.server.discuss;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.kernel.common.swagger.annotation.EnableKernelSwagger2;
import com.kernel.common.security.annotation.EnableTWTResourceServer;
import com.kernel.common.security.annotation.EnableTWTFeignClients;

@EnableKernelSwagger2
@EnableTWTResourceServer
@EnableTWTFeignClients
@SpringBootApplication
public class DiscussApplication {
    public static void main(String[] args) {
        SpringApplication.run(DiscussApplication.class, args);
    }
}

package com.kernel.server.discuss;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.kernel.framework.openfeign.annotation.EnableTWTFeignClients;
import com.kernel.framework.core.annotation.EnableKernelConfig;
import com.kernel.framework.security.annotation.EnableTWTResourceServer;
import com.kernel.framework.swagger.annotation.EnableKernelSwagger2;
import org.mybatis.spring.annotation.MapperScan;

@EnableKernelSwagger2
@EnableTWTResourceServer
@MapperScan("com.kernel.**.mapper")
@EnableKernelConfig
@EnableTWTFeignClients
@SpringBootApplication
public class DiscussApplication {
    public static void main(String[] args) {
        SpringApplication.run(DiscussApplication.class, args);
    }
}

package ru.netology.netspringcloudserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class NetSpringCloudServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(NetSpringCloudServerApplication.class, args);
    }

}

package com.project;


import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@Slf4j
@SpringBootApplication
public class CompletableFutureTrain {




    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(CompletableFutureTrain.class, args);

        String[] activeProfiles = context.getEnvironment().getActiveProfiles();
        for (String activeProfile : activeProfiles) {
            log.info("当前使用的profile 是:{},端口号:{}", activeProfile, context.getEnvironment().getProperty("server.port"));
        }


    }

}
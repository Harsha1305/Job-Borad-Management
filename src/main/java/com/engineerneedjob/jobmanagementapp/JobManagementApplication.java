package com.engineerneedjob.jobmanagementapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@EnableMongoAuditing
public class JobManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(JobManagementApplication.class, args);
    }

}

package com.example.creatorstore;

import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvEntry;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.ZoneId;
import java.util.TimeZone;

@SpringBootApplication
public class CreatorStoreApplication {

    public static void main(String[] args) {

        System.setProperty("user.timezone", "Asia/Kolkata");
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));

//        System.out.println(System.getProperty("user.timezone"));
//        System.out.println(TimeZone.getDefault());
//        System.out.println(TimeZone.getDefault().getID());

        //configuration of dotenv - java
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
        dotenv.entries().forEach((DotenvEntry entry) -> System.setProperty(entry.getKey(), entry.getValue()));

        SpringApplication.run(CreatorStoreApplication.class, args);
    }
}
//package com.tian.tianchatbot.demo;
//
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.context.annotation.Bean;
//
//@SpringBootApplication
//public class ChatServiceInvokeTest {
//
//    public static void main(String[] args) {
//        SpringApplication.run(ChatServiceInvokeTest.class, args);
//    }
//
//    @Bean
//    public CommandLineRunner demo(ChatService chatService) {
//        return args -> {
//            chatService.test();
//        };
//    }
//}
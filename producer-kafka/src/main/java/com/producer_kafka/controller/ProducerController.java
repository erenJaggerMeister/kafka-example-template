package com.producer_kafka.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.producer_kafka.service.ProducerService;

@RestController
@RequestMapping("/producer")
public class ProducerController {

    @Autowired
    private ProducerService service;

    @PostMapping("/send")
    public String sendMessage(@RequestParam String message){
        this.service.sendMessage(message);
        return "Message send: "+message;
    }
}

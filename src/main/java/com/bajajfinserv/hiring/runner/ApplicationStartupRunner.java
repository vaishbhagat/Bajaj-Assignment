package com.bajajfinserv.hiring.runner;

import com.bajajfinserv.hiring.service.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ApplicationStartupRunner implements CommandLineRunner {

    @Autowired
    private WebhookService webhookService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Application started - Initializing webhook process...");
        webhookService.executeWebhookProcess();
    }
}
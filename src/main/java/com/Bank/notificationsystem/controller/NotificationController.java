package com.Bank.notificationsystem.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Bank.notificationsystem.service.NotificationService;
@RestController
public class NotificationController {
    private final NotificationService service;
    public NotificationController(NotificationService service) {
        this.service = service;
    }
    @GetMapping("/withdraw")
    public String withdraw(@RequestParam double amount,
                           @RequestParam String email) {
        service.sendWithdrawalAlert(amount, email);
        return "Request processed";
    }
}


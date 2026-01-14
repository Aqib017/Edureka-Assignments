package com.Bank.notificationsystem.gateway;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
@Component
@Profile("dev")
public class ConsoleGateway implements MessageGateway {
    @Override
    public void send(String message, String recipient) {
        System.out.println("DEV MODE");
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}


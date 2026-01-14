package com.Bank.notificationsystem.service;
import org.springframework.stereotype.Service;
import com.Bank.notificationsystem.config.BankConfigProperties;
import com.Bank.notificationsystem.gateway.MessageGateway;
@Service
public class NotificationService {
    private final MessageGateway messageGateway;
    private final BankConfigProperties config;
    public NotificationService(MessageGateway messageGateway, BankConfigProperties config) {
        this.messageGateway = messageGateway;
        this.config = config;
    }
    public void sendWithdrawalAlert(double amount, String recipient) {
        if (amount > config.getDailyWithdrawalLimit()) {
            String msg = "Withdrawal Alert: " + amount +
                    "\nSupport: " + config.getSupportEmail();
            messageGateway.send(msg, recipient);
        }
    }
}


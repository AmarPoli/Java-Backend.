package com.codingshuttle.amar.Module1Introduction.imple;

import com.codingshuttle.amar.Module1Introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@Qualifier("SmsNotif")
@ConditionalOnProperty(name = "notification.type", havingValue = "sms")
public class SmsNotificationService implements NotificationService {


    @Override
    public void send(String message) {
        System.out.println("Sms Sending..."+message);
    }
}

package com.codingshuttle.amar.Module1Introduction.imple;

import com.codingshuttle.amar.Module1Introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Primary
@Component
@Qualifier("EmailNotif")
@ConditionalOnProperty(name = "notification.type", havingValue = "email")
public class EmailNotificationService implements NotificationService {


    @Override
    public void send(String message) {
        System.out.println("Email sanding..."+message);

    }
}

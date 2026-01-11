package com.priyanshu.module1Introduction.impl;

import com.priyanshu.module1Introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@Qualifier("email")// Now whatever qualifier value is required, it will be called
//@ConditionalOnProperty(name = "Notification.type", havingValue = "email") // these values are defined in application.properties
public class EmailNotificationService implements NotificationService {
    public void send(String message){
        System.out.println("Email sending..."+message);
    }
}

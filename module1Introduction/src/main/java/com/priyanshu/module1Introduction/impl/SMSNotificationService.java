package com.priyanshu.module1Introduction.impl;

import com.priyanshu.module1Introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
//@Primary //If there more services with component annotations then this makes the priority and call this class.
@Component
@Qualifier("sms")
//@ConditionalOnProperty(name = "Notification.type", havingValue = "sms")
public class SMSNotificationService implements NotificationService {
    public void send(String message){
        System.out.println("SMS sending..."+message);
    }
}

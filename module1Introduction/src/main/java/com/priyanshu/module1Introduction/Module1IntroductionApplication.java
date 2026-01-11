package com.priyanshu.module1Introduction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {
//    @Autowired
//    NotificationService notificationServiceObj; -- Field DI

//    final NotificationService notificationServiceObj;
//    public Module1IntroductionApplication(NotificationService notificationServiceObj){
//        this.notificationServiceObj = notificationServiceObj; //Constructor DI
//    }

//    public Module1IntroductionApplication(@Qualifier("sms") NotificationService notificationServiceObj){
//        this.notificationServiceObj = notificationServiceObj; //Constructor DI
//    } //Now using qualifier annotation will take us to the correct required services

//    public Module1IntroductionApplication(NotificationService notificationServiceObj){
//        this.notificationServiceObj = notificationServiceObj; // now using conditionalonproperty
//    }

    @Autowired
    Map<String, NotificationService> notificationServiceMap = new HashMap<>();

	public static void main(String[] args) {

        SpringApplication.run(Module1IntroductionApplication.class, args);

	}

    @Override
    public void run(String... args){
//        NotificationService notificationServiceObj = new NotificationService();
//        Note - Although NotificationService is an interface and cannot create an object. What if it was not.. Issue here
//        is tight coupling with the service. Let's say in future if I have to use different types of notification
//        services like EmailNotificationService, then i have to change the object creation everytime for this.
//        NotificationService notificationServiceObj = new SmsNotificationService();
//        notificationServiceObj.send("Hello");
//        Note - Now we will inject beans and can call services based on the required services with annotations in their respective
//        page.

//        notificationServiceObj.send("Hello");

//        Now to get instances of all the services we will use MAP
        for (var notificationServiceMap: notificationServiceMap.entrySet()){
            System.out.println(notificationServiceMap.getKey());
            notificationServiceMap.getValue().send("Hello");
        }
    }
}

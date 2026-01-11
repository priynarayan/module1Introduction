package com.priyanshu.module1Introduction;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class AppConfig {
    @Bean
    public PaymentService paymentService(){
        return new PaymentService();
    }
}

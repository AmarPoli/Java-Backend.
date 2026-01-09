package com.codingshuttle.amar.Module1Introduction;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class AppConfig {

    @Bean
    public PaymentService paymentService(){

        // more logic

        return new PaymentService();

    }
}

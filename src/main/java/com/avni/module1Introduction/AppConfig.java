package com.avni.module1Introduction;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Bean
    @Scope("prototype") //now by using this different object will be created now
    PaymentService paymentService(){
        return new PaymentService();
    }
}

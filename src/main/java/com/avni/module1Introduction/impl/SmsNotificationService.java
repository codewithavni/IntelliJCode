package com.avni.module1Introduction.impl;

import com.avni.module1Introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.sql.SQLOutput;
@Component
@Qualifier("SmsNotif")
//@ConditionalOnProperty(name = "notification.type", havingValue = "sms")

public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Sms sending..."+message);
    }
}

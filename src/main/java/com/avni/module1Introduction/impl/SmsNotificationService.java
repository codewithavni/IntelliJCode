package com.avni.module1Introduction.impl;

import com.avni.module1Introduction.NotificationService;

import java.sql.SQLOutput;

public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Sms sending..."+message);
    }
}

package com.avni.module1Introduction.impl;

import com.avni.module1Introduction.NotificationService;

public class EmailNotificationService implements NotificationService {


    @Override
    public void send(String message) {
        System.out.println("Email sending.."+message);
    }
}

package com.bxv.store.notifications;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service("sms")
@Qualifier
public class SMSNotificationServices implements  NotificationService {

    @Override
    public void sendMessage(String message) {
        System.out.println("SMS");
        System.out.println("Message:" + message);
    }
}

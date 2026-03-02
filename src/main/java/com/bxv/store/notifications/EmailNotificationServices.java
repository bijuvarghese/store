package com.bxv.store.notifications;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("email")
@Primary
public class EmailNotificationServices  implements  NotificationService {

    @Override
    public void sendMessage(String message) {
        System.out.println("EMAIL");
        System.out.println("Message:" + message);
    }
}

package com.bxv.store;

import com.bxv.store.notifications.NotificationManager;
import com.bxv.store.order.OrderService;
import com.bxv.store.userregistration.NotificationService;
import com.bxv.store.userregistration.User;
import com.bxv.store.userregistration.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class StoreApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(StoreApplication.class, args);
        // var orderService = context.getBean(OrderService.class);
        // orderService.setPaymentService(new StripePaymentService());
        // orderService.placeOrder();

        // var notificationService = context.getBean(NotificationManager.class);
        // notificationService.sendMessage("Hello world");

        // var resource = context.getBean(HeavyResource.class);

        var userService = context.getBean(UserService.class);
        User user1 = new User("Biju", "b@b.com", "pwd**");
        User user2 = new User("Biju", "b@b.com", "pwd**");
        User user3 = new User("Biju", "b3@b.com", "pwd**");
        userService.registerUser(user1);
        userService.registerUser(user2);
        userService.registerUser(user3);

//        context.close();
    }

}

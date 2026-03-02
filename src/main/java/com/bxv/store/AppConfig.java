package com.bxv.store;

import com.bxv.store.order.OrderService;
import com.bxv.store.payments.PaymentService;
import com.bxv.store.payments.PaypalPaymentService;
import com.bxv.store.payments.StripePaymentService;
import com.bxv.store.userregistration.EmailNotificationService;
import com.bxv.store.userregistration.InMemmoryUserRepository;
import com.bxv.store.userregistration.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Configuration
public class AppConfig {

    @Value("${payment.method}")
    private String paymentMethod;

    @Bean
    public PaymentService stripe() {
        return new StripePaymentService();
    }

    @Bean
    public PaymentService paypal() {
        return new PaypalPaymentService();
    }
    @Bean
    //@Scope("prototype")
    public OrderService orderService() {
        if (this.paymentMethod.equals("stripe")) {
            return new OrderService(stripe());
        } else {
            return new OrderService(paypal());
        }
    }

    @Bean
    @Lazy
    public HeavyResource heavyResource() {
        return new HeavyResource();
    }

    @Bean
    public EmailNotificationService emailNotificationService(
            @Value("${mail.host}") String mailHost,
            @Value("${mail.port}") String mailPort
    ) {
        return new EmailNotificationService(mailHost, mailPort);
    }

    @Bean
    public InMemmoryUserRepository inMemmoryUserRepository() {
        return new InMemmoryUserRepository();
    }
    @Bean
    public UserService userService(EmailNotificationService emailNotificationService, InMemmoryUserRepository inMemmoryUserRepository) {
        return new UserService(inMemmoryUserRepository, emailNotificationService);
    }
}

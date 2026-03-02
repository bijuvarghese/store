package com.bxv.store.payments;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

//@Service("stripe")
//@Primary
public class StripePaymentService implements PaymentService {

    @Value("${stripe.apiUrl}")
    private String apiUrl;

    @Value("${stripe.enabled}")
    private boolean enabled;

    @Value("${stripe.supportedCurrencies}")
    private List<String> supportedCurrencies;

    @Value("${stripe.timeout}")
    private Number timeout;

    @Override
    public void processPayment(double amount) {
        System.out.println("Stripe");
        System.out.println("ApiURL" + apiUrl);
        System.out.println("enabled" + enabled);
        System.out.println("supportedCurrencies" + supportedCurrencies);
        System.out.println("timeout" + timeout);
        System.out.println("Amount: " + amount);
    }
}

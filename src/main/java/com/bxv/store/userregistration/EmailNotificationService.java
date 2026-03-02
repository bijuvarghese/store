package com.bxv.store.userregistration;

public class EmailNotificationService implements NotificationService {

    private final String serverUrl;
    private final String port;

    public EmailNotificationService(String serverUrl, String port) {
        this.serverUrl = serverUrl;
        this.port = port;
    }

    @Override
    public void sendMessage(String message, String emailId) {
        System.out.println("Host:" + this.serverUrl);
        System.out.println("Port:" + this.port);
        System.out.println("Sending Message: To:" + emailId);
        System.out.println("Message: " + message);
    }
}

package com.bxv.store.userregistration;

public class UserService {
    private UserRepository userRepository;
    private NotificationService notificationService;

    public UserService(UserRepository userRepository, NotificationService notificationService) {
        this.notificationService = notificationService;
        this.userRepository = userRepository;
    }

    public void registerUser(User user) {
        System.out.println("-----------------------------------------------------------");
        if(this.userRepository.save(user)) {
            this.notificationService.sendMessage("user created", user.getEmailId());
            this.userRepository.checkIfUserIsSaved(user);
        }
    }
}

package examples.tips;

import java.util.Optional;
import java.util.function.Supplier;

public class OptionalExample {

    void execute() {
        var user1 = new User("user1", "+34 767", null);
        var user2 = new User("user2", null, "user2@gmail.com");
        var user3 = new User("user3", "+33 123", "user3@gmail.com");

        contact(user1);
        contact(user2);
        contact(user3);
    }

    record User(String name, String phone, String email) {

        Optional<String> getPhone() {
            return Optional.ofNullable(phone);
        }

        Optional<String> getEmail() {
            return Optional.ofNullable(email);
        }

    }

    private void contact(User user) {
        user.getPhone()
                .map(_ -> sendSms(user))
                .orElseGet(() -> sendEmail(user));
    }

    private String sendSms(User user) {
        System.out.println("Sending sms to user " + user);
        return user.getPhone()
                .map(phone -> user + " contacted by phone " + phone)
                .orElse("No PHONE contact for user " + user);
    }

    private String sendEmail(User user) {
        System.out.println("Sending email to user " + user);
        return user.getEmail()
                .map(email -> user + " contacted by email " + email)
                .orElse("No EMAIL contact for user " + user);
    }

}

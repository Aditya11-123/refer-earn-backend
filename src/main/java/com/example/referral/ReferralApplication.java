package com.example.referral;

import com.example.referral.model.Referral;
import com.example.referral.model.User;
import com.example.referral.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;

@SpringBootApplication
public class ReferralApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReferralApplication.class, args);
    }

    // Preload some dummy data for testing
    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository) {
        return args -> {
            if (userRepository.count() == 0) {
                User user = new User();
                user.setName("Aditya");
                user.setReferralLink("https://refer-earn-app.com/ref/abc123");

                Referral r1 = new Referral();
                r1.setName("Rahul");
                r1.setStatus("Success");

                Referral r2 = new Referral();
                r2.setName("Priya");
                r2.setStatus("Pending");

                Referral r3 = new Referral();
                r3.setName("Ankit");
                r3.setStatus("Failed");

                user.setReferrals(Arrays.asList(r1, r2, r3));
                userRepository.save(user);
            }
        };
    }
}

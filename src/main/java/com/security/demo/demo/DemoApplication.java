package com.security.demo.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.security.demo.demo.entity.Coupon;
import com.security.demo.demo.repository.CouponRepository;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner seed(CouponRepository couponRepository) {
        return args -> {
            if (couponRepository.count() == 0) {
                BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
                String token = "123456"; // sample token for initial testing
                String hash = encoder.encode(token);
                Coupon sample = new Coupon("WELCOME-10", hash);
                couponRepository.save(sample);
            }
        };
    }
}

package org.example.spbootpr1;

import lombok.RequiredArgsConstructor;
import org.example.spbootpr1.repository.CustomerRepo;
import org.example.spbootpr1.repository.OrderRepo;
import org.example.spbootpr1.servise.SeedService;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@RequiredArgsConstructor
@SpringBootApplication
public class Spbootpr1Application {

    public static void main(String[] args) {
        SpringApplication.run(Spbootpr1Application.class, args);


    }
    @Bean
    ApplicationRunner testDataLoader(OrderRepo orderRepo, CustomerRepo customerRepo, SeedService seedService) {
        return args -> {
            seedService.seed();
//            seedService.addAndRemoveItem();
//            seedService.deleteCustomer();
            seedService.testRemove();
            System.out.println("=== Test data saved ===");
        };
    }
}

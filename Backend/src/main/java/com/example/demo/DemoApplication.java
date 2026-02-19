package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.demo.model.UserRole;
import com.example.demo.repository.UserRepository;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner seedUsers(UserRepository repo) {
    return args -> {

        if (repo.findByMobile("999999999").isEmpty()) {

            repo.save(User.builder()
                    .name("Test User")
                    .mobile("999999999")
                    .password("12345678")
                    .role(UserRole.USER)
                    .build());
        }

        if (repo.findByMobile("admin").isEmpty()) {

            repo.save(User.builder()
                    .name("Admin")
                    .mobile("admin")
                    .password("admin")
                    .role(UserRole.ADMIN)
                    .build());
        }

        if (repo.findByMobile("worker1").isEmpty()) {

            repo.save(User.builder()
                    .name("Worker 1")
                    .mobile("worker1")
                    .password("worker1")
                    .role(UserRole.WORKER)
                    .build());
        }
    };
}

	

}



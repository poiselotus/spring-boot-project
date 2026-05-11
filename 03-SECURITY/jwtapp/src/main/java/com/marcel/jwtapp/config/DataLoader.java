package com.marcel.jwtapp.config;

import com.marcel.jwtapp.entity.AppUser;
import com.marcel.jwtapp.entity.Customer;
import com.marcel.jwtapp.repository.AppUserRepository;
import com.marcel.jwtapp.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final AppUserRepository appUserRepository;
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(AppUserRepository appUserRepository,
                      CustomerRepository customerRepository,
                      PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Create test users
        if (appUserRepository.count() == 0) {
            AppUser user1 = new AppUser("admin", passwordEncoder.encode("password"));
            AppUser user2 = new AppUser("marcel", passwordEncoder.encode("1234"));

            appUserRepository.save(user1);
            appUserRepository.save(user2);

            System.out.println("Test users created: admin/password, marcel/1234");
        }

        // Create test customers
        if (customerRepository.count() == 0) {
            Customer customer1 = new Customer("John", "Doe", "john.doe@example.com", "+1234567890", "123 Main St, New York, NY 10001");
            Customer customer2 = new Customer("Jane", "Smith", "jane.smith@example.com", "+0987654321", "456 Oak Ave, Los Angeles, CA 90210");
            Customer customer3 = new Customer("Bob", "Johnson", "bob.johnson@example.com", "+1122334455", "789 Pine Rd, Chicago, IL 60601");

            customerRepository.save(customer1);
            customerRepository.save(customer2);
            customerRepository.save(customer3);

            System.out.println("Test customers created!");
        }
    }
}
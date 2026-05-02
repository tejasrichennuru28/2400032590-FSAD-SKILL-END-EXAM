package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ClientDemo implements CommandLineRunner {

    @Autowired
    private CustomerService service;

    @Override
    public void run(String... args) {
        service.insertCustomer();
        service.updateCustomer(1);
    }
}